// default package

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.util.Property;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class yh0 implements Runnable {
    public final /* synthetic */ byte a;
    public int b;
    public final /* synthetic */ Object c;

    public yh0(ChatActivityEnterView chatActivityEnterView) {
        this.a = (byte) 1;
        this.c = chatActivityEnterView;
        this.b = -1;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int currentPage;
        byte b = this.a;
        Object obj = this.c;
        switch (b) {
            case 0:
                ai0 ai0Var = (ai0) obj;
                if (ai0Var.a && ai0Var.getParent() != null && this.b == ai0Var.c) {
                    ai0Var.a = false;
                    if (ai0Var.l()) {
                        try {
                            ai0Var.performHapticFeedback(0);
                        } catch (Exception unused) {
                        }
                        MotionEvent obtain = MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0);
                        ai0Var.onTouchEvent(obtain);
                        obtain.recycle();
                        break;
                    }
                }
                break;
            case 1:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj;
                i12 i12Var = chatActivityEnterView.Y0;
                if (i12Var != null && (currentPage = i12Var.getCurrentPage()) != this.b) {
                    this.b = currentPage;
                    boolean z = chatActivityEnterView.p4;
                    boolean z2 = currentPage == 1 || currentPage == 2;
                    chatActivityEnterView.p4 = z2;
                    boolean z3 = chatActivityEnterView.q4;
                    chatActivityEnterView.q4 = currentPage == 0;
                    if (chatActivityEnterView.r4) {
                        if (chatActivityEnterView.J2 != 0) {
                            chatActivityEnterView.f2(currentPage != 0 ? 1 : 2, true);
                            chatActivityEnterView.S();
                        } else if (!z2) {
                            chatActivityEnterView.g2(false, true, false, true);
                        }
                    }
                    if (z != chatActivityEnterView.p4 || z3 != chatActivityEnterView.q4) {
                        chatActivityEnterView.R(true);
                        break;
                    }
                }
                break;
            case 2:
                int i = this.b;
                si2 si2Var = (si2) obj;
                bo9 layoutManager = si2Var.u1.getLayoutManager();
                if (layoutManager != null) {
                    int min = i > si2Var.I1 ? Math.min(i + 1, si2Var.p1.d.size() - 1) : Math.max(i - 1, 0);
                    mi2 mi2Var = si2Var.z1;
                    mi2Var.a = min;
                    layoutManager.v0(mi2Var);
                }
                si2Var.I1 = i;
                break;
            case 3:
                int i2 = this.b;
                qe8 qe8Var = (qe8) obj;
                if (((yh0) qe8Var.f) == this) {
                    ArrayList arrayList = new ArrayList();
                    TextView textView = (TextView) ((ArrayList) qe8Var.b).get(i2);
                    Property property = View.SCALE_X;
                    arrayList.add(ObjectAnimator.ofFloat(textView, (Property<TextView, Float>) property, 0.0f));
                    Property property2 = View.SCALE_Y;
                    arrayList.add(ObjectAnimator.ofFloat(textView, (Property<TextView, Float>) property2, 0.0f));
                    Property property3 = View.ALPHA;
                    arrayList.add(ObjectAnimator.ofFloat(textView, (Property<TextView, Float>) property3, 0.0f));
                    TextView textView2 = (TextView) ((ArrayList) qe8Var.c).get(i2);
                    arrayList.add(ObjectAnimator.ofFloat(textView2, (Property<TextView, Float>) property, 1.0f));
                    arrayList.add(ObjectAnimator.ofFloat(textView2, (Property<TextView, Float>) property2, 1.0f));
                    arrayList.add(ObjectAnimator.ofFloat(textView2, (Property<TextView, Float>) property3, 1.0f));
                    AnimatorSet animatorSet = new AnimatorSet();
                    qe8Var.e = animatorSet;
                    animatorSet.setDuration(150L);
                    ((AnimatorSet) qe8Var.e).playTogether(arrayList);
                    ((AnimatorSet) qe8Var.e).addListener(new v48(this, (byte) 6));
                    ((AnimatorSet) qe8Var.e).start();
                    break;
                }
                break;
            case 4:
                uwa uwaVar = (uwa) obj;
                if (uwaVar.a && uwaVar.getParent() != null && this.b == uwaVar.c) {
                    uwaVar.a = false;
                    try {
                        uwaVar.performHapticFeedback(0);
                    } catch (Exception unused2) {
                    }
                    int i3 = uwaVar.h;
                    if (i3 >= 0) {
                        uwaVar.y.c(((CharSequence) uwaVar.I.get(i3)).toString(), true);
                    }
                    MotionEvent obtain2 = MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0);
                    uwaVar.onTouchEvent(obtain2);
                    obtain2.recycle();
                    break;
                }
                break;
            case 5:
                ((fcf) obj).b(this.b);
                break;
            default:
                ((crh) obj).H.b(this.b);
                break;
        }
    }

    public /* synthetic */ yh0(Object obj, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
    }

    public /* synthetic */ yh0(ViewGroup viewGroup, byte b) {
        this.a = b;
        this.c = viewGroup;
    }
}
