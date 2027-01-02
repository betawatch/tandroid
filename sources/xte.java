// default package

import android.text.TextUtils;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class xte implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yte b;

    public /* synthetic */ xte(yte yteVar, byte b) {
        this.a = b;
        this.b = yteVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        yte yteVar = this.b;
        switch (b) {
            case 0:
                yteVar.j0();
                break;
            default:
                for (gcf gcfVar : yteVar.f) {
                    gcfVar.e();
                }
                za zaVar = yteVar.a;
                if (zaVar != null && zaVar.j3 != null) {
                    if (yteVar.r != xc6.c() || !TextUtils.equals(yteVar.s, yte.l0())) {
                        yteVar.a.j3.O(true);
                        break;
                    }
                }
                break;
        }
    }
}
