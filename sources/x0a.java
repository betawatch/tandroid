// default package

import android.view.View;
import java.util.List;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class x0a implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ z0a b;
    public final /* synthetic */ Integer c;

    public /* synthetic */ x0a(z0a z0aVar, Integer num, byte b) {
        this.a = b;
        this.b = z0aVar;
        this.c = num;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        z0a z0aVar = this.b;
        switch (b) {
            case 0:
                z0aVar.d(this.c);
                break;
            default:
                Integer num = this.c;
                if (num != null) {
                    try {
                        z0aVar.T.performHapticFeedback(0, 1);
                    } catch (Exception unused) {
                    }
                    vz9 vz9Var = (vz9) z0aVar;
                    d1a d1aVar = (d1a) vz9Var.W.f;
                    List list = d1a.e2;
                    d1aVar.j();
                    ytb ytbVar = new ytb();
                    View view = vz9Var.U;
                    long j = ((n0a) view).e.documentId;
                    ytbVar.document_id = j;
                    d1aVar.n(view, Long.valueOf(j), ((n0a) vz9Var.U).e.document, vz9Var.V, num);
                    if (vz9Var.V == null) {
                        ut6.e0(d1aVar.c0).G1(ytbVar);
                        break;
                    }
                }
                break;
        }
    }
}
