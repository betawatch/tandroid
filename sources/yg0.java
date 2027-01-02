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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class yg0 implements Runnable {
    public final /* synthetic */ byte a;
    public int b;
    public final /* synthetic */ Object c;

    public yg0(ChatActivityEnterView chatActivityEnterView) {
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
                ah0 ah0Var = (ah0) obj;
                if (ah0Var.a && ah0Var.getParent() != null && this.b == ah0Var.c) {
                    ah0Var.a = false;
                    if (ah0Var.n()) {
                        try {
                            ah0Var.performHapticFeedback(0);
                        } catch (Exception unused) {
                        }
                        MotionEvent obtain = MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0);
                        ah0Var.onTouchEvent(obtain);
                        obtain.recycle();
                        break;
                    }
                }
                break;
            case 1:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj;
                ay1 ay1Var = chatActivityEnterView.Y0;
                if (ay1Var != null && (currentPage = ay1Var.getCurrentPage()) != this.b) {
                    this.b = currentPage;
                    boolean z = chatActivityEnterView.p4;
                    boolean z2 = currentPage == 1 || currentPage == 2;
                    chatActivityEnterView.p4 = z2;
                    boolean z3 = chatActivityEnterView.q4;
                    chatActivityEnterView.q4 = currentPage == 0;
                    if (chatActivityEnterView.r4) {
                        if (chatActivityEnterView.J2 != 0) {
                            chatActivityEnterView.g2(currentPage != 0 ? 1 : 2, true);
                            chatActivityEnterView.S();
                        } else if (!z2) {
                            chatActivityEnterView.h2(false, true, false, true);
                        }
                    }
                    if (z != chatActivityEnterView.p4 || z3 != chatActivityEnterView.q4) {
                        chatActivityEnterView.Q(true);
                        break;
                    }
                }
                break;
            case 2:
                int i = this.b;
                be2 be2Var = (be2) obj;
                k89 layoutManager = be2Var.u1.getLayoutManager();
                if (layoutManager != null) {
                    int min = i > be2Var.I1 ? Math.min(i + 1, be2Var.p1.d.size() - 1) : Math.max(i - 1, 0);
                    yd2 yd2Var = be2Var.z1;
                    yd2Var.a = min;
                    layoutManager.v0(yd2Var);
                }
                be2Var.I1 = i;
                break;
            case 3:
                int i2 = this.b;
                l28 l28Var = (l28) obj;
                if (((yg0) l28Var.f) == this) {
                    ArrayList arrayList = new ArrayList();
                    TextView textView = (TextView) ((ArrayList) l28Var.b).get(i2);
                    Property property = View.SCALE_X;
                    arrayList.add(ObjectAnimator.ofFloat(textView, (Property<TextView, Float>) property, 0.0f));
                    Property property2 = View.SCALE_Y;
                    arrayList.add(ObjectAnimator.ofFloat(textView, (Property<TextView, Float>) property2, 0.0f));
                    Property property3 = View.ALPHA;
                    arrayList.add(ObjectAnimator.ofFloat(textView, (Property<TextView, Float>) property3, 0.0f));
                    TextView textView2 = (TextView) ((ArrayList) l28Var.c).get(i2);
                    arrayList.add(ObjectAnimator.ofFloat(textView2, (Property<TextView, Float>) property, 1.0f));
                    arrayList.add(ObjectAnimator.ofFloat(textView2, (Property<TextView, Float>) property2, 1.0f));
                    arrayList.add(ObjectAnimator.ofFloat(textView2, (Property<TextView, Float>) property3, 1.0f));
                    AnimatorSet animatorSet = new AnimatorSet();
                    l28Var.e = animatorSet;
                    animatorSet.setDuration(150L);
                    ((AnimatorSet) l28Var.e).playTogether(arrayList);
                    ((AnimatorSet) l28Var.e).addListener(new rr7(this, (byte) 7));
                    ((AnimatorSet) l28Var.e).start();
                    break;
                }
                break;
            case 4:
                dea deaVar = (dea) obj;
                if (deaVar.a && deaVar.getParent() != null && this.b == deaVar.c) {
                    deaVar.a = false;
                    try {
                        deaVar.performHapticFeedback(0);
                    } catch (Exception unused2) {
                    }
                    int i3 = deaVar.h;
                    if (i3 >= 0) {
                        deaVar.y.A(((CharSequence) deaVar.I.get(i3)).toString(), true);
                    }
                    MotionEvent obtain2 = MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0);
                    deaVar.onTouchEvent(obtain2);
                    obtain2.recycle();
                    break;
                }
                break;
            case 5:
                ((kfg) obj).b(this.b);
                break;
            default:
                ((wti) obj).H.b(this.b);
                break;
        }
    }

    public /* synthetic */ yg0(Object obj, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
    }

    public /* synthetic */ yg0(ViewGroup viewGroup, byte b) {
        this.a = b;
        this.c = viewGroup;
    }
}
