// default package

import android.content.Intent;
import java.util.ArrayList;
import org.telegram.messenger.a;
import org.telegram.ui.PopupNotificationActivity;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final /* synthetic */ class x48 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ h58 b;
    public final /* synthetic */ ArrayList c;

    public /* synthetic */ x48(h58 h58Var, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = h58Var;
        this.c = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                h58 h58Var = this.b;
                h58Var.x = this.c;
                Intent intent = new Intent(a.b, (Class<?>) PopupNotificationActivity.class);
                intent.putExtra("force", true);
                intent.putExtra("currentAccount", h58Var.currentAccount);
                intent.setFlags(268763140);
                a.b.startActivity(intent);
                a.b.sendBroadcast(new Intent("android.intent.action.CLOSE_SYSTEM_DIALOGS"));
                break;
            case 1:
                h58 h58Var2 = this.b;
                ArrayList arrayList = this.c;
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    h58Var2.w.remove(arrayList.get(i));
                }
                j38.e().k(j38.m4, new Object[0]);
                break;
            case 2:
                h58 h58Var3 = this.b;
                ArrayList arrayList2 = this.c;
                int size2 = arrayList2.size();
                for (int i2 = 0; i2 < size2; i2++) {
                    h58Var3.w.remove(arrayList2.get(i2));
                }
                j38.e().k(j38.m4, new Object[0]);
                break;
            case 3:
                h58 h58Var4 = this.b;
                ArrayList arrayList3 = this.c;
                int size3 = arrayList3.size();
                for (int i3 = 0; i3 < size3; i3++) {
                    h58Var4.w.remove(arrayList3.get(i3));
                }
                j38.e().k(j38.m4, new Object[0]);
                break;
            default:
                h58 h58Var5 = this.b;
                ArrayList arrayList4 = this.c;
                int size4 = arrayList4.size();
                for (int i4 = 0; i4 < size4; i4++) {
                    h58Var5.w.remove(arrayList4.get(i4));
                }
                j38.e().k(j38.m4, new Object[0]);
                break;
        }
    }
}
