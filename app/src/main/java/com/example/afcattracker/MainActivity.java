package com.example.afcattracker;

import android.app.Activity;
import android.appwidget.AppWidgetManager;
import android.os.Bundle;
import android.graphics.Typeface;
import android.view.Gravity;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.ScrollView;
import android.widget.TextView;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;

public class MainActivity extends Activity {
    private LinearLayout content;
    private TextView overallText;
    private ProgressBar overallBar;

    private int dp(int value) {
        return (int) (value * getResources().getDisplayMetrics().density + 0.5f);
    }

    @Override public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        buildScreen();
        refreshProgress();
    }

    private void buildScreen() {
        ScrollView scroll = new ScrollView(this);
        scroll.setFillViewport(true);
        content = new LinearLayout(this);
        content.setOrientation(LinearLayout.VERTICAL);
        content.setPadding(dp(18), dp(20), dp(18), dp(28));
        content.setBackgroundColor(Color.rgb(246, 248, 252));
        scroll.addView(content);
        setContentView(scroll);

        TextView title = new TextView(this);
        title.setText("AFCAT 01/2027");
        title.setTextSize(25);
        title.setTypeface(null, Typeface.BOLD);
        title.setTextColor(Color.rgb(20, 48, 82));
        content.addView(title);

        TextView subtitle = new TextView(this);
        subtitle.setText("PAPER 1 • SYLLABUS TRACKER");
        subtitle.setTextSize(12);
        subtitle.setTextColor(Color.rgb(95, 110, 130));
        subtitle.setPadding(0, dp(3), 0, dp(16));
        content.addView(subtitle);

        LinearLayout summary = new LinearLayout(this);
        summary.setOrientation(LinearLayout.VERTICAL);
        summary.setPadding(dp(16), dp(14), dp(16), dp(14));
        GradientDrawable bg = new GradientDrawable();
        bg.setColor(Color.WHITE);
        bg.setCornerRadius(dp(16));
        summary.setBackground(bg);
        content.addView(summary);

        overallText = new TextView(this);
        overallText.setTextSize(24);
        overallText.setTypeface(null, Typeface.BOLD);
        overallText.setTextColor(Color.rgb(20, 48, 82));
        summary.addView(overallText);

        overallBar = new ProgressBar(this, null, android.R.attr.progressBarStyleHorizontal);
        overallBar.setMax(Topics.totalTopics());
        LinearLayout.LayoutParams barParams = new LinearLayout.LayoutParams(
            ViewGroup.LayoutParams.MATCH_PARENT, dp(9));
        barParams.topMargin = dp(9);
        summary.addView(overallBar, barParams);

        TextView exam = new TextView(this);
        exam.setText("Exam: 31 January 2027  •  100 questions  •  300 marks");
        exam.setTextSize(12);
        exam.setTextColor(Color.rgb(95, 110, 130));
        exam.setPadding(0, dp(10), 0, 0);
        summary.addView(exam);

        for (int s = 0; s < Topics.SUBJECTS.length; s++) {
            final int subjectIndex = s;
            TextView heading = new TextView(this);
            heading.setText(Topics.SUBJECTS[s][0]);
            heading.setTextSize(17);
            heading.setTypeface(null, Typeface.BOLD);
            heading.setTextColor(Color.rgb(20, 48, 82));
            heading.setPadding(dp(2), dp(22), 0, dp(7));
            content.addView(heading);

            TextView subProgress = new TextView(this);
            subProgress.setTag("subject_progress_" + s);
            subProgress.setTextSize(11);
            subProgress.setTextColor(Color.rgb(100, 116, 139));
            content.addView(subProgress);

            for (int t = 1; t < Topics.SUBJECTS[s].length; t++) {
                final int topicIndex = t;
                CheckBox check = new CheckBox(this);
                check.setText(Topics.SUBJECTS[s][t]);
                check.setTextSize(14);
                check.setTextColor(Color.rgb(35, 45, 60));
                check.setPadding(dp(4), dp(3), dp(4), dp(3));
                check.setButtonTintList(android.content.res.ColorStateList.valueOf(Color.rgb(37, 99, 235)));
                check.setChecked(ProgressStore.isDone(this, s, t));
                content.addView(check);
                check.setOnCheckedChangeListener((button, checked) -> {
                    ProgressStore.setDone(this, subjectIndex, topicIndex, checked);
                    refreshProgress();
                    StudyWidgetProvider.updateAll(this);
                });
            }
        }

        TextView footer = new TextView(this);
        footer.setText("Progress is saved on this phone. Add the AFCAT Progress widget from your Android home-screen widget picker.");
        footer.setTextSize(12);
        footer.setTextColor(Color.rgb(100, 116, 139));
        footer.setPadding(0, dp(24), 0, 0);
        content.addView(footer);
    }

    private void refreshProgress() {
        if (overallText == null) return;
        int completed = ProgressStore.completed(this);
        int total = Topics.totalTopics();
        int percent = Math.round(completed * 100f / total);
        overallText.setText(percent + "%  •  " + completed + " of " + total + " topics");
        overallBar.setProgress(completed);
        for (int s = 0; s < Topics.SUBJECTS.length; s++) {
            TextView label = content.findViewWithTag("subject_progress_" + s);
            if (label != null) {
                int count = ProgressStore.subjectCompleted(this, s);
                label.setText(count + " / " + (Topics.SUBJECTS[s].length - 1) + " completed");
            }
        }
    }
}
