// default package

import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class vc6 extends l5a {
    public final /* synthetic */ byte d;
    public final /* synthetic */ View e;

    public /* synthetic */ vc6(View view, byte b) {
        this.d = b;
        this.e = view;
    }

    @Override // l5a
    public final boolean a() {
        return i() > 0;
    }

    @Override // l5a
    public final boolean b() {
        return i() < h();
    }

    @Override // l5a
    public final void c(boolean z) {
        int i;
        int max;
        switch (this.d) {
            case 0:
                i = 5;
                break;
            default:
                i = 1;
                break;
        }
        if (z) {
            i *= -1;
        }
        int min = Math.min(h(), Math.max(0, i() + i));
        switch (this.d) {
            case 0:
                n5a n5aVar = ((xc6) this.e).h;
                float f = min / 100.0f;
                n5aVar.y.n(true, f);
                n5aVar.setProgress(f);
                break;
            case 1:
                if (((qj8) this.e).s.f8 > 0 && (max = Math.max(0, Math.min(((qj8) this.e).s.f8 - 1, min))) != ((qj8) this.e).s.e8) {
                    qj8 qj8Var = (qj8) this.e;
                    qj8Var.r = qj8Var.s.e8;
                    ((qj8) this.e).s.e8 = max;
                    ((qj8) this.e).s.O();
                    ((qj8) this.e).invalidate();
                    int i2 = ((qj8) this.e).s.e8;
                    qj8 qj8Var2 = (qj8) this.e;
                    if (i2 != qj8Var2.r) {
                        qj8Var2.s.x1(1);
                        break;
                    }
                }
                break;
            default:
                ((eua) this.e).setOption(min);
                break;
        }
    }

    @Override // l5a
    public final CharSequence d() {
        switch (this.d) {
            case 1:
                StringBuilder sb = new StringBuilder(ag6.M0(2131754730, "AccDescrVideoQuality"));
                if (((qj8) this.e).s.f8 > 0) {
                    sb.append(", ");
                    sb.append(((qj8) this.e).s.e8 + 1);
                    sb.append(" / ");
                    sb.append(((qj8) this.e).s.f8);
                }
                sb.append(", ");
                sb.append(((qj8) this.e).h);
                sb.append(" – ");
                sb.append(((qj8) this.e).n);
                return sb.toString();
            case 2:
                eua euaVar = (eua) this.e;
                int i = euaVar.J;
                String[] strArr = euaVar.G;
                if (i < strArr.length) {
                    return strArr[i];
                }
                return null;
            default:
                return super.d();
        }
    }

    @Override // l5a
    public final void e(View view, AccessibilityNodeInfo accessibilityNodeInfo) {
        switch (this.d) {
            case 0:
                super.e(view, accessibilityNodeInfo);
                accessibilityNodeInfo.setEnabled(true);
                break;
            default:
                super.e(view, accessibilityNodeInfo);
                break;
        }
    }

    public final int h() {
        switch (this.d) {
            case 0:
                return 100;
            case 1:
                return Math.max(0, ((qj8) this.e).s.f8 - 1);
            default:
                return ((eua) this.e).G.length - 1;
        }
    }

    public final int i() {
        switch (this.d) {
            case 0:
                return rc6.c();
            case 1:
                return ((qj8) this.e).s.e8;
            default:
                return ((eua) this.e).J;
        }
    }

    @Override // android.view.View.AccessibilityDelegate
    public final void onPopulateAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
        switch (this.d) {
            case 0:
                super.onPopulateAccessibilityEvent(view, accessibilityEvent);
                StringBuilder sb = new StringBuilder(ag6.M0(2131748611, null));
                sb.append(", ");
                int c = rc6.c();
                if (c <= 0) {
                    sb.append(ag6.M0(2131748619, null));
                } else if (c >= 100) {
                    sb.append(ag6.M0(2131748618, null));
                } else {
                    sb.append(ag6.a0(null, null, 2131754844, Integer.valueOf(Math.round(c))));
                }
                accessibilityEvent.setContentDescription(sb);
                ((xc6) this.e).setContentDescription(sb);
                break;
            default:
                super.onPopulateAccessibilityEvent(view, accessibilityEvent);
                break;
        }
    }
}
