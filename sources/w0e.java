// default package

import android.content.SharedPreferences;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final /* synthetic */ class w0e implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ h1e b;

    public /* synthetic */ w0e(h1e h1eVar, byte b) {
        this.a = b;
        this.b = h1eVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        h1e h1eVar = this.b;
        switch (b) {
            case 0:
                q28 f = q28.f(h1eVar.currentAccount);
                int i = wp7.A5;
                f.k(2, 512);
                break;
            default:
                h1eVar.a.b();
                h1eVar.b.b();
                h1eVar.d.clear();
                SharedPreferences.Editor edit = h1eVar.getUserConfig().j().edit();
                for (String str : h1eVar.getUserConfig().j().getAll().keySet()) {
                    if (str.startsWith("topics_load_offset_message_id_")) {
                        edit.remove(str);
                    }
                    if (str.startsWith("topics_load_offset_date_")) {
                        edit.remove(str);
                    }
                    if (str.startsWith("topics_load_offset_topic_id_")) {
                        edit.remove(str);
                    }
                    if (str.startsWith("topics_end_reached_")) {
                        edit.remove(str);
                    }
                }
                edit.apply();
                break;
        }
    }
}
