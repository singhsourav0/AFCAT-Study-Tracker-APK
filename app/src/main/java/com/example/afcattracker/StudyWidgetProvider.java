package com.example.afcattracker;

import android.app.PendingIntent;
import android.appwidget.AppWidgetManager;
import android.appwidget.AppWidgetProvider;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.widget.RemoteViews;

public class StudyWidgetProvider extends AppWidgetProvider {
    @Override public void onUpdate(Context context, AppWidgetManager manager, int[] ids) {
        for (int id : ids) updateOne(context, manager, id);
    }

    public static void updateAll(Context context) {
        AppWidgetManager manager = AppWidgetManager.getInstance(context);
        int[] ids = manager.getAppWidgetIds(new ComponentName(context, StudyWidgetProvider.class));
        for (int id : ids) updateOne(context, manager, id);
    }

    private static void updateOne(Context context, AppWidgetManager manager, int id) {
        int done = ProgressStore.completed(context);
        int total = Topics.totalTopics();
        int percent = Math.round(done * 100f / total);
        RemoteViews views = new RemoteViews(context.getPackageName(), R.layout.study_widget);
        views.setTextViewText(R.id.widget_percent, percent + "%");
        views.setTextViewText(R.id.widget_count, done + " of " + total + " topics completed");
        views.setProgressBar(R.id.widget_progress, total, done, false);
        String[] names = {"English", "General Awareness", "Numerical Ability", "Reasoning"};
        for (int i = 0; i < names.length; i++) {
            int count = ProgressStore.subjectCompleted(context, i);
            int totalSubject = Topics.SUBJECTS[i].length - 1;
            views.setTextViewText(
                context.getResources().getIdentifier("widget_subject_" + i, "id", context.getPackageName()),
                names[i] + "  " + count + "/" + totalSubject);
        }
        Intent launch = new Intent(context, MainActivity.class);
        PendingIntent pending = PendingIntent.getActivity(
            context, 0, launch, PendingIntent.FLAG_UPDATE_CURRENT | PendingIntent.FLAG_IMMUTABLE);
        views.setOnClickPendingIntent(R.id.widget_root, pending);
        manager.updateAppWidget(id, views);
    }
}
