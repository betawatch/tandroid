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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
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
                j12 j12Var = chatActivityEnterView.Y0;
                if (j12Var != null && (currentPage = j12Var.getCurrentPage()) != this.b) {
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
                ti2 ti2Var = (ti2) obj;
                ap9 layoutManager = ti2Var.u1.getLayoutManager();
                if (layoutManager != null) {
                    int min = i > ti2Var.I1 ? Math.min(i + 1, ti2Var.p1.d.size() - 1) : Math.max(i - 1, 0);
                    ni2 ni2Var = ti2Var.z1;
                    ni2Var.a = min;
                    layoutManager.v0(ni2Var);
                }
                ti2Var.I1 = i;
                break;
            case 3:
                int i2 = this.b;
                qf8 qf8Var = (qf8) obj;
                if (((yh0) qf8Var.f) == this) {
                    ArrayList arrayList = new ArrayList();
                    TextView textView = (TextView) ((ArrayList) qf8Var.b).get(i2);
                    Property property = View.SCALE_X;
                    arrayList.add(ObjectAnimator.ofFloat(textView, (Property<TextView, Float>) property, 0.0f));
                    Property property2 = View.SCALE_Y;
                    arrayList.add(ObjectAnimator.ofFloat(textView, (Property<TextView, Float>) property2, 0.0f));
                    Property property3 = View.ALPHA;
                    arrayList.add(ObjectAnimator.ofFloat(textView, (Property<TextView, Float>) property3, 0.0f));
                    TextView textView2 = (TextView) ((ArrayList) qf8Var.c).get(i2);
                    arrayList.add(ObjectAnimator.ofFloat(textView2, (Property<TextView, Float>) property, 1.0f));
                    arrayList.add(ObjectAnimator.ofFloat(textView2, (Property<TextView, Float>) property2, 1.0f));
                    arrayList.add(ObjectAnimator.ofFloat(textView2, (Property<TextView, Float>) property3, 1.0f));
                    AnimatorSet animatorSet = new AnimatorSet();
                    qf8Var.e = animatorSet;
                    animatorSet.setDuration(150L);
                    ((AnimatorSet) qf8Var.e).playTogether(arrayList);
                    ((AnimatorSet) qf8Var.e).addListener(new j58(this, (byte) 6));
                    ((AnimatorSet) qf8Var.e).start();
                    break;
                }
                break;
            case 4:
                uxa uxaVar = (uxa) obj;
                if (uxaVar.a && uxaVar.getParent() != null && this.b == uxaVar.c) {
                    uxaVar.a = false;
                    try {
                        uxaVar.performHapticFeedback(0);
                    } catch (Exception unused2) {
                    }
                    int i3 = uxaVar.h;
                    if (i3 >= 0) {
                        uxaVar.y.c(((CharSequence) uxaVar.I.get(i3)).toString(), true);
                    }
                    MotionEvent obtain2 = MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0);
                    uxaVar.onTouchEvent(obtain2);
                    obtain2.recycle();
                    break;
                }
                break;
            case 5:
                ((udf) obj).b(this.b);
                break;
            default:
                ((rsh) obj).H.b(this.b);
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
