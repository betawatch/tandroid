// default package

import android.content.Context;
import android.text.style.CharacterStyle;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zn1 implements Runnable {
    public final /* synthetic */ byte a = 1;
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
                c1d c1dVar = (c1d) obj;
                bm.f3(new szc((f1d) obj3, new b1d(((Context) obj2).getApplicationContext(), i, b2, c1dVar), c1dVar, (byte) 3));
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ zn1(f1d f1dVar, Context context, int i, int i2, c1d c1dVar) {
        this.d = f1dVar;
        this.e = context;
        this.b = i;
        this.c = i2;
        this.f = c1dVar;
    }
}
