package com.example.afcattracker;

import android.content.Context;
import android.content.SharedPreferences;

public final class ProgressStore {
    private static final String PREFS = "afcat_progress";
    private ProgressStore() {}

    private static SharedPreferences prefs(Context context) {
        return context.getSharedPreferences(PREFS, Context.MODE_PRIVATE);
    }

    public static boolean isDone(Context context, int subject, int topic) {
        return prefs(context).getBoolean(key(subject, topic), false);
    }

    public static void setDone(Context context, int subject, int topic, boolean done) {
        prefs(context).edit().putBoolean(key(subject, topic), done).apply();
    }

    public static int completed(Context context) {
        int count = 0;
        for (int s = 0; s < Topics.SUBJECTS.length; s++) {
            for (int t = 1; t < Topics.SUBJECTS[s].length; t++) {
                if (isDone(context, s, t)) count++;
            }
        }
        return count;
    }

    public static int subjectCompleted(Context context, int subject) {
        int count = 0;
        for (int t = 1; t < Topics.SUBJECTS[subject].length; t++) {
            if (isDone(context, subject, t)) count++;
        }
        return count;
    }

    private static String key(int subject, int topic) {
        return "s" + subject + "_t" + topic;
    }
}
