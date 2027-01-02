// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class w95 implements RequestDelegate {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ long b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ fq7 d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ TLMethod g;

    public /* synthetic */ w95(vb5 vb5Var, long j, bf[] bfVarArr, w8d w8dVar, boolean z, mke mkeVar) {
        this.d = vb5Var;
        this.b = j;
        this.e = bfVarArr;
        this.f = w8dVar;
        this.c = z;
        this.g = mkeVar;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, bvb bvbVar) {
        byte b = this.a;
        TLMethod tLMethod = this.g;
        Object obj = this.f;
        Object obj2 = this.e;
        fq7 fq7Var = this.d;
        switch (b) {
            case 0:
                vb5 vb5Var = (vb5) fq7Var;
                bf[] bfVarArr = (bf[]) obj2;
                w8d w8dVar = (w8d) obj;
                mke mkeVar = (mke) tLMethod;
                long j = this.b;
                if (tLObject == null) {
                    pm.h3(new yt0(vb5Var, bfVarArr, this.c, bvbVar, j, mkeVar));
                    break;
                } else {
                    rd7.w1(vb5Var.m1.a).d4((k8d) tLObject, false);
                    pm.h3(new qa7((Object) vb5Var, j, (Object) bfVarArr, (Object) w8dVar, (byte) 11));
                    break;
                }
            default:
                rd7 rd7Var = (rd7) fq7Var;
                k11 k11Var = (k11) obj2;
                e eVar = (e) obj;
                m2e m2eVar = (m2e) tLMethod;
                if (bvbVar != null) {
                    pm.h3(new fb7((Object) rd7Var, (Object) bvbVar, (Object) eVar, (Object) m2eVar, this.c, (byte) 0));
                    break;
                } else {
                    rd7Var.d4((k8d) tLObject, false);
                    pm.i3(new u77(rd7Var, this.b, (byte) 16), 1000L);
                    if (k11Var != null) {
                        pm.h3(k11Var);
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ w95(rd7 rd7Var, long j, k11 k11Var, e eVar, m2e m2eVar, boolean z) {
        this.d = rd7Var;
        this.b = j;
        this.e = k11Var;
        this.f = eVar;
        this.g = m2eVar;
        this.c = z;
    }
}
