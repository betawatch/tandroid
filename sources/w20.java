// default package

import android.widget.FrameLayout;
import java.io.File;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class w20 implements xjf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ d40 b;

    public /* synthetic */ w20(d40 d40Var, byte b) {
        this.a = b;
        this.b = d40Var;
    }

    @Override // xjf
    public final void a(Object obj) {
        dsb I0;
        byte b = this.a;
        d40 d40Var = this.b;
        switch (b) {
            case 0:
                n57 n57Var = (n57) obj;
                if (n57Var != null && d40Var.o2 != null && (I0 = n57Var.I0()) != null) {
                    if (I0.id == 0) {
                        bf bfVar = new bf(3, null, d40Var.getContext());
                        bfVar.r(180L);
                        File file = new File(n57Var.k.attachPath);
                        if (file.exists()) {
                            sc4.I(d40Var.a).i0(new ec7(d40Var, bfVar, I0, (byte) 6), file.getAbsolutePath());
                            break;
                        }
                    } else {
                        dyd dydVar = new dyd();
                        izb izbVar = new izb((byte) 0);
                        dydVar.id = izbVar;
                        izbVar.id = I0.id;
                        izbVar.access_hash = I0.access_hash;
                        izbVar.file_reference = I0.file_reference;
                        md7 md7Var = d40Var.o2;
                        if (md7Var != null) {
                            md7Var.c.add(0, md7Var.d(I0));
                            md7Var.e();
                        }
                        d40Var.p2.clear();
                        d40Var.p2.addAll(d40Var.o2.c);
                        d40Var.s1.f();
                        ConnectionsManager.getInstance(d40Var.a).sendRequest(dydVar, null);
                        break;
                    }
                }
                break;
            default:
                FrameLayout frameLayout = (FrameLayout) d40Var.b;
                ave aveVar = d40Var.K0;
                new d41(frameLayout, aveVar).o(c41.J, aveVar).j();
                break;
        }
    }
}
