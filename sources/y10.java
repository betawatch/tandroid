// default package

import android.widget.FrameLayout;
import java.io.File;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class y10 implements pic {
    public final /* synthetic */ byte a;
    public final /* synthetic */ f30 b;

    public /* synthetic */ y10(f30 f30Var, byte b) {
        this.a = b;
        this.b = f30Var;
    }

    @Override // pic
    public final void a(Object obj) {
        TLRPC.Document F0;
        byte b = this.a;
        f30 f30Var = this.b;
        switch (b) {
            case 0:
                s87 s87Var = (s87) obj;
                if (s87Var != null && f30Var.l2 != null && (F0 = s87Var.F0()) != null) {
                    if (F0.id == 0) {
                        pd pdVar = new pd(3, null, f30Var.getContext());
                        pdVar.q(180L);
                        File file = new File(s87Var.k.attachPath);
                        if (file.exists()) {
                            pe4.H(f30Var.a).h0(new st(f30Var, pdVar, F0, (byte) 4), file.getAbsolutePath());
                            break;
                        }
                    } else {
                        TLRPC.TL_account_saveMusic tL_account_saveMusic = new TLRPC.TL_account_saveMusic();
                        TLRPC.TL_inputDocument tL_inputDocument = new TLRPC.TL_inputDocument();
                        tL_account_saveMusic.id = tL_inputDocument;
                        tL_inputDocument.id = F0.id;
                        tL_inputDocument.access_hash = F0.access_hash;
                        tL_inputDocument.file_reference = F0.file_reference;
                        tg7 tg7Var = f30Var.l2;
                        if (tg7Var != null) {
                            tg7Var.c.add(0, tg7Var.d(F0));
                            tg7Var.e();
                        }
                        f30Var.m2.clear();
                        f30Var.m2.addAll(f30Var.l2.c);
                        f30Var.p1.f();
                        ConnectionsManager.getInstance(f30Var.a).sendRequest(tL_account_saveMusic, null);
                        break;
                    }
                }
                break;
            default:
                FrameLayout frameLayout = (FrameLayout) f30Var.b;
                rtb rtbVar = f30Var.H0;
                new b41(frameLayout, rtbVar).o(a41.G, rtbVar).j();
                break;
        }
    }
}
