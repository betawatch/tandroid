// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class z08 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ ege c;

    public /* synthetic */ z08(int i, ege egeVar, byte b) {
        this.a = b;
        this.b = i;
        this.c = egeVar;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        final ege egeVar = this.c;
        final int i = this.b;
        switch (b) {
            case 0:
                final byte b2 = 0;
                an.h3(new Runnable() { // from class: a18
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        ege egeVar2 = egeVar;
                        int i2 = i;
                        TLObject tLObject2 = tLObject;
                        switch (b3) {
                            case 0:
                                b2c p = tLObject2 instanceof lic ? b18.p((lic) tLObject2) : null;
                                b18.a(i2, p);
                                egeVar2.a(Boolean.valueOf(p != null));
                                break;
                            default:
                                boolean z = tLObject2 instanceof b2c;
                                if (z) {
                                    b18.a(i2, (b2c) tLObject2);
                                }
                                if (egeVar2 != null) {
                                    egeVar2.a(Boolean.valueOf(z));
                                    break;
                                }
                                break;
                        }
                    }
                });
                break;
            default:
                final byte b3 = 1;
                an.h3(new Runnable() { // from class: a18
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b3;
                        ege egeVar2 = egeVar;
                        int i2 = i;
                        TLObject tLObject2 = tLObject;
                        switch (b32) {
                            case 0:
                                b2c p = tLObject2 instanceof lic ? b18.p((lic) tLObject2) : null;
                                b18.a(i2, p);
                                egeVar2.a(Boolean.valueOf(p != null));
                                break;
                            default:
                                boolean z = tLObject2 instanceof b2c;
                                if (z) {
                                    b18.a(i2, (b2c) tLObject2);
                                }
                                if (egeVar2 != null) {
                                    egeVar2.a(Boolean.valueOf(z));
                                    break;
                                }
                                break;
                        }
                    }
                });
                break;
        }
    }
}
