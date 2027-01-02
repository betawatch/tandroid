// default package

import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;
import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class x38 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ z38 b;
    public final /* synthetic */ bvb c;
    public final /* synthetic */ TLObject d;

    public /* synthetic */ x38(z38 z38Var, TLObject tLObject, bvb bvbVar) {
        this.a = (byte) 0;
        this.b = z38Var;
        this.d = tLObject;
        this.c = bvbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                z38 z38Var = this.b;
                TLObject tLObject = this.d;
                bvb bvbVar = this.c;
                i48 i48Var = z38Var.e;
                if (tLObject instanceof Vector) {
                    i48Var.H = new wdd();
                    Vector vector = (Vector) tLObject;
                    int size = vector.objects.size();
                    for (int i = 0; i < size; i++) {
                        i48Var.H.values.add((ytc) vector.objects.get(i));
                    }
                    z38Var.a();
                    break;
                } else {
                    if ("APP_VERSION_OUTDATED".equals(bvbVar.text)) {
                        sk.u0(i48Var.getParentActivity(), md6.M0(2131743171, null), true);
                    } else {
                        i48Var.X1(md6.M0(R.string.AppName, null), bvbVar.text);
                    }
                    i48Var.Y1(true, false);
                    break;
                }
            case 1:
                z38 z38Var2 = this.b;
                bvb bvbVar2 = this.c;
                TLObject tLObject2 = this.d;
                if (bvbVar2 == null) {
                    oed oedVar = (oed) tLObject2;
                    z38Var2.e.N = oedVar;
                    TwoStepVerificationActivity.l0(oedVar);
                    z38Var2.b();
                    break;
                }
                break;
            default:
                z38 z38Var3 = this.b;
                bvb bvbVar3 = this.c;
                TLObject tLObject3 = this.d;
                if (bvbVar3 == null) {
                    oed oedVar2 = (oed) tLObject3;
                    z38Var3.e.N = oedVar2;
                    TwoStepVerificationActivity.l0(oedVar2);
                    Utilities.e.b(new uv7((Object) z38Var3, (Object) z38Var3.b, (Object) z38Var3.d, (byte) 6));
                    break;
                }
                break;
        }
    }

    public /* synthetic */ x38(z38 z38Var, bvb bvbVar, TLObject tLObject, byte b) {
        this.a = b;
        this.b = z38Var;
        this.c = bvbVar;
        this.d = tLObject;
    }
}
