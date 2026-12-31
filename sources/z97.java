// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class z97 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ da7 b;

    public /* synthetic */ z97(da7 da7Var, byte b) {
        this.a = b;
        this.b = da7Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, final jxb jxbVar) {
        byte b = this.a;
        final da7 da7Var = this.b;
        switch (b) {
            case 0:
                final byte b2 = 0;
                pm.h3(new Runnable() { // from class: y97
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        TLObject tLObject2 = tLObject;
                        jxb jxbVar2 = jxbVar;
                        da7 da7Var2 = da7Var;
                        switch (b3) {
                            case 0:
                                da7Var2.n0(jxbVar2, tLObject2);
                                break;
                            case 1:
                                da7Var2.l0(jxbVar2, tLObject2);
                                break;
                            default:
                                da7Var2.m0(jxbVar2, tLObject2);
                                break;
                        }
                    }
                });
                break;
            case 1:
                final byte b3 = 1;
                pm.h3(new Runnable() { // from class: y97
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b3;
                        TLObject tLObject2 = tLObject;
                        jxb jxbVar2 = jxbVar;
                        da7 da7Var2 = da7Var;
                        switch (b32) {
                            case 0:
                                da7Var2.n0(jxbVar2, tLObject2);
                                break;
                            case 1:
                                da7Var2.l0(jxbVar2, tLObject2);
                                break;
                            default:
                                da7Var2.m0(jxbVar2, tLObject2);
                                break;
                        }
                    }
                });
                break;
            default:
                final byte b4 = 2;
                pm.h3(new Runnable() { // from class: y97
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b4;
                        TLObject tLObject2 = tLObject;
                        jxb jxbVar2 = jxbVar;
                        da7 da7Var2 = da7Var;
                        switch (b32) {
                            case 0:
                                da7Var2.n0(jxbVar2, tLObject2);
                                break;
                            case 1:
                                da7Var2.l0(jxbVar2, tLObject2);
                                break;
                            default:
                                da7Var2.m0(jxbVar2, tLObject2);
                                break;
                        }
                    }
                });
                break;
        }
    }
}
