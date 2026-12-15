// default package

import android.view.View;
import java.util.Locale;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes3.dex */
public final /* synthetic */ class xzc implements cnc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ m1d b;

    public /* synthetic */ xzc(m1d m1dVar, byte b) {
        this.a = b;
        this.b = m1dVar;
    }

    @Override // cnc
    public final void a(Object obj) {
        byte b = this.a;
        m1d m1dVar = this.b;
        switch (b) {
            case 0:
                Boolean bool = (Boolean) obj;
                m1dVar.J0.setClickable(!bool.booleanValue());
                m1dVar.K0.setClickable(!bool.booleanValue());
                if (bool.booleanValue()) {
                    m1dVar.k0 = 1;
                    m1dVar.x0.setPosition(1);
                    m1dVar.x0.post(new tzc(m1dVar, (byte) 9));
                    break;
                }
                break;
            case 1:
                m1dVar.q0 = ((String) obj).trim().toLowerCase(Locale.ROOT);
                akc[] akcVarArr = m1dVar.z0;
                akc akcVar = akcVarArr[1];
                if (akcVar != null) {
                    m1d.h1(akcVar, true);
                    akcVarArr[1].A0(0);
                    akcVarArr[1].post(new tzc(m1dVar, (byte) 9));
                    break;
                }
                break;
            case 2:
                float floatValue = ((Float) obj).floatValue();
                if (m1dVar.I0 != floatValue) {
                    m1dVar.I0 = floatValue;
                    float w = ds1.w(floatValue, 0.6f, 1.0f, 0.0f);
                    int i = 0;
                    while (true) {
                        int childCount = m1dVar.H0.getChildCount();
                        uyb uybVar = m1dVar.H0;
                        if (i >= childCount) {
                            uybVar.setImportantForAccessibility(floatValue != 0.0f ? 4 : 0);
                            m1dVar.H0.requestLayout();
                            break;
                        } else {
                            View childAt = uybVar.getChildAt(i);
                            childAt.setAlpha(w);
                            childAt.setPivotY(0.0f);
                            childAt.setScaleY(1.0f - floatValue);
                            i++;
                        }
                    }
                }
                break;
            case 3:
                m1dVar.I0((String) obj);
                break;
            default:
                TLRPC.User user = (TLRPC.User) obj;
                if (!m1dVar.isFinished) {
                    if (user != null) {
                        m1dVar.presentFragment(new x4d(user));
                        break;
                    } else {
                        bm.f3(new tzc(m1dVar, (byte) 17));
                        break;
                    }
                }
                break;
        }
    }
}
