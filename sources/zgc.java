// default package

import android.content.SharedPreferences;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class zgc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ khc b;

    public /* synthetic */ zgc(khc khcVar, byte b) {
        this.a = b;
        this.b = khcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        khc khcVar = this.b;
        switch (b) {
            case 0:
                v18 f = v18.f(khcVar.currentAccount);
                int i = ep7.z5;
                f.k(2, 512);
                break;
            default:
                khcVar.a.b();
                khcVar.b.b();
                khcVar.d.clear();
                SharedPreferences.Editor edit = khcVar.getUserConfig().j().edit();
                for (String str : khcVar.getUserConfig().j().getAll().keySet()) {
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
