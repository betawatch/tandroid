// default package

import android.content.SharedPreferences;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class zn0 {
    public volatile boolean a;
    public volatile boolean b;

    public final boolean a() {
        if (!this.a) {
            synchronized (this) {
                if (!this.a) {
                    SharedPreferences sharedPreferences = dba.a;
                    sharedPreferences.contains("round_video_composition");
                    this.b = sharedPreferences.getBoolean("round_video_composition", true);
                    this.a = true;
                }
            }
        }
        return this.b;
    }
}
