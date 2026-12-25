// default package

import android.content.SharedPreferences;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final /* synthetic */ class vhc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gic b;

    public /* synthetic */ vhc(gic gicVar, byte b) {
        this.a = b;
        this.b = gicVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        gic gicVar = this.b;
        switch (b) {
            case 0:
                v28 f = v28.f(gicVar.currentAccount);
                int i = cq7.A5;
                f.k(2, 512);
                break;
            default:
                gicVar.a.b();
                gicVar.b.b();
                gicVar.d.clear();
                SharedPreferences.Editor edit = gicVar.getUserConfig().j().edit();
                for (String str : gicVar.getUserConfig().j().getAll().keySet()) {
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
