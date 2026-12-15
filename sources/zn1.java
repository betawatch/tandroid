// default package

import android.content.Context;
import android.text.style.CharacterStyle;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zn1 implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ int b;
    public final /* synthetic */ byte c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ zn1(gw1 gw1Var, int i, int i2, CharacterStyle characterStyle, yd2 yd2Var) {
        this.d = gw1Var;
        this.b = i;
        this.c = i2;
        this.e = characterStyle;
        this.f = yd2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Object obj = this.f;
        byte b2 = this.c;
        int i = this.b;
        Object obj2 = this.e;
        Object obj3 = this.d;
        switch (b) {
            case 0:
                gw1 gw1Var = (gw1) obj3;
                gw1Var.xc = i;
                gw1Var.yc = b2;
                gw1Var.zc = (CharacterStyle) obj2;
                ((yd2) obj).invalidate();
                break;
            default:
                p1d p1dVar = (p1d) obj;
                bm.f3(new f0d((s1d) obj3, new o1d(((Context) obj2).getApplicationContext(), i, b2, p1dVar), p1dVar, (byte) 3));
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ zn1(s1d s1dVar, Context context, int i, int i2, p1d p1dVar) {
        this.d = s1dVar;
        this.e = context;
        this.b = i;
        this.c = i2;
        this.f = p1dVar;
    }
}
