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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class zg0 implements Runnable {
    public final /* synthetic */ byte a;
    public int b;
    public final /* synthetic */ Object c;

    public zg0(ChatActivityEnterView chatActivityEnterView) {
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
                bh0 bh0Var = (bh0) obj;
                if (bh0Var.a && bh0Var.getParent() != null && this.b == bh0Var.c) {
                    bh0Var.a = false;
                    if (bh0Var.o()) {
                        try {
                            bh0Var.performHapticFeedback(0);
                        } catch (Exception unused) {
                        }
                        MotionEvent obtain = MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0);
                        bh0Var.onTouchEvent(obtain);
                        obtain.recycle();
                        break;
                    }
                }
                break;
            case 1:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj;
                ny1 ny1Var = chatActivityEnterView.Y0;
                if (ny1Var != null && (currentPage = ny1Var.getCurrentPage()) != this.b) {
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
                        chatActivityEnterView.R(true);
                        break;
                    }
                }
                break;
            case 2:
                int i = this.b;
                we2 we2Var = (we2) obj;
                cc9 layoutManager = we2Var.u1.getLayoutManager();
                if (layoutManager != null) {
                    int min = i > we2Var.I1 ? Math.min(i + 1, we2Var.p1.d.size() - 1) : Math.max(i - 1, 0);
                    te2 te2Var = we2Var.z1;
                    te2Var.a = min;
                    layoutManager.v0(te2Var);
                }
                we2Var.I1 = i;
                break;
            case 3:
                int i2 = this.b;
                b58 b58Var = (b58) obj;
                if (((zg0) b58Var.f) == this) {
                    ArrayList arrayList = new ArrayList();
                    TextView textView = (TextView) ((ArrayList) b58Var.b).get(i2);
                    Property property = View.SCALE_X;
                    arrayList.add(ObjectAnimator.ofFloat(textView, (Property<TextView, Float>) property, 0.0f));
                    Property property2 = View.SCALE_Y;
                    arrayList.add(ObjectAnimator.ofFloat(textView, (Property<TextView, Float>) property2, 0.0f));
                    Property property3 = View.ALPHA;
                    arrayList.add(ObjectAnimator.ofFloat(textView, (Property<TextView, Float>) property3, 0.0f));
                    TextView textView2 = (TextView) ((ArrayList) b58Var.c).get(i2);
                    arrayList.add(ObjectAnimator.ofFloat(textView2, (Property<TextView, Float>) property, 1.0f));
                    arrayList.add(ObjectAnimator.ofFloat(textView2, (Property<TextView, Float>) property2, 1.0f));
                    arrayList.add(ObjectAnimator.ofFloat(textView2, (Property<TextView, Float>) property3, 1.0f));
                    AnimatorSet animatorSet = new AnimatorSet();
                    b58Var.e = animatorSet;
                    animatorSet.setDuration(150L);
                    ((AnimatorSet) b58Var.e).playTogether(arrayList);
                    ((AnimatorSet) b58Var.e).addListener(new eu7(this, (byte) 7));
                    ((AnimatorSet) b58Var.e).start();
                    break;
                }
                break;
            case 4:
                tia tiaVar = (tia) obj;
                if (tiaVar.a && tiaVar.getParent() != null && this.b == tiaVar.c) {
                    tiaVar.a = false;
                    try {
                        tiaVar.performHapticFeedback(0);
                    } catch (Exception unused2) {
                    }
                    int i3 = tiaVar.h;
                    if (i3 >= 0) {
                        tiaVar.y.C(((CharSequence) tiaVar.I.get(i3)).toString(), true);
                    }
                    MotionEvent obtain2 = MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0);
                    tiaVar.onTouchEvent(obtain2);
                    obtain2.recycle();
                    break;
                }
                break;
            case 5:
                ((ofg) obj).b(this.b);
                break;
            default:
                ((dui) obj).H.b(this.b);
                break;
        }
    }

    public /* synthetic */ zg0(Object obj, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
    }

    public /* synthetic */ zg0(ViewGroup viewGroup, byte b) {
        this.a = b;
        this.c = viewGroup;
    }
}
