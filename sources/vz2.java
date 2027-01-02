// default package

import android.content.Context;
import android.content.DialogInterface;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class vz2 implements DialogInterface.OnDismissListener {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ boolean[] b;
    public final /* synthetic */ boolean[] c;
    public final /* synthetic */ int d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;

    public /* synthetic */ vz2(boolean[] zArr, er6 er6Var, boolean[] zArr2, xjf xjfVar, int[] iArr, int i) {
        this.b = zArr;
        this.e = er6Var;
        this.c = zArr2;
        this.f = xjfVar;
        this.h = iArr;
        this.d = i;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        Object obj = this.h;
        Object obj2 = this.f;
        int i = this.d;
        Object obj3 = this.e;
        boolean[] zArr = this.c;
        boolean[] zArr2 = this.b;
        switch (b) {
            case 0:
                xjf xjfVar = (xjf) obj2;
                int[] iArr = (int[]) obj;
                zArr2[0] = true;
                ((er6) obj3).run();
                if (!zArr[0]) {
                    zArr[0] = true;
                    xjfVar.a(null);
                }
                if (iArr[0] >= 0) {
                    ConnectionsManager.getInstance(i).cancelRequest(iArr[0], true);
                    iArr[0] = -1;
                    break;
                }
                break;
            default:
                Context context = (Context) obj3;
                w8d w8dVar = (w8d) obj2;
                av0 av0Var = (av0) obj;
                if (!zArr2[0] && !zArr[0]) {
                    zArr[0] = true;
                    tai.e(context, i, w8dVar.id);
                    av0Var.a(Boolean.TRUE, "cancelled");
                    break;
                }
                break;
        }
    }

    public /* synthetic */ vz2(boolean[] zArr, boolean[] zArr2, Context context, int i, w8d w8dVar, av0 av0Var) {
        this.b = zArr;
        this.c = zArr2;
        this.e = context;
        this.d = i;
        this.f = w8dVar;
        this.h = av0Var;
    }
}
