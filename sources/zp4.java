// default package

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class zp4 extends i01 implements f38 {
    public static final /* synthetic */ int v1 = 0;
    public int k1;
    public final ew l1;
    public final ta2 m1;
    public final TextView n1;
    public AnimatorSet o1;
    public final View p1;
    public int q1;
    public boolean r1;
    public wq2 s1;
    public final ArrayList t1;
    public final ArrayList u1;

    public zp4(gq3 gq3Var, ArrayList arrayList) {
        super(gq3Var.getParentActivity(), false);
        E();
        this.u1 = arrayList;
        this.t1 = new ArrayList(gq3Var.getMessagesController().L0);
        int i = 0;
        while (true) {
            byte b = 1;
            if (i >= this.t1.size()) {
                Activity parentActivity = gq3Var.getParentActivity();
                ve2 ve2Var = new ve2(this, parentActivity);
                this.b = ve2Var;
                ve2Var.setWillNotDraw(false);
                ViewGroup viewGroup = this.b;
                int i2 = this.v0;
                viewGroup.setPadding(i2, 0, i2, 0);
                FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, cn.i1(), 51);
                layoutParams.topMargin = cn.M(48.0f);
                View view = new View(parentActivity);
                this.p1 = view;
                n9c.h(l8c.P5, null, view);
                view.setAlpha(0.0f);
                view.setVisibility(4);
                view.setTag(1);
                this.b.addView(view, layoutParams);
                ew ewVar = new ew((byte) 20, (Context) parentActivity, (Object) this);
                this.l1 = ewVar;
                ewVar.setTag(14);
                getContext();
                ewVar.setLayoutManager(new di6(1, false));
                ta2 ta2Var = new ta2(this, parentActivity, (byte) 4);
                this.m1 = ta2Var;
                ewVar.setAdapter(ta2Var);
                ewVar.setVerticalScrollBarEnabled(false);
                ewVar.setPadding(cn.M(10.0f), 0, cn.M(10.0f), 0);
                ewVar.setClipToPadding(false);
                n9c.l(ewVar, 21, l8c.u5, null);
                ewVar.setOnScrollListener(new bt2(this, (byte) 14));
                ewVar.setOnItemClickListener(new ep4(this, b));
                this.b.addView(ewVar, mgf.d(-1, -1.0f, 51, 0.0f, 48.0f, 0.0f, 0.0f));
                TextView textView = new TextView(parentActivity);
                this.n1 = textView;
                textView.setLines(1);
                textView.setSingleLine(true);
                n9c.X(textView, l8c.d5, null);
                textView.setTextSize(1, 20.0f);
                n9c.G(textView, l8c.e5, null);
                n9c.C(textView, l8c.f5, null);
                textView.setEllipsize(TextUtils.TruncateAt.END);
                textView.setPadding(cn.M(24.0f), 0, cn.M(24.0f), 0);
                textView.setGravity(16);
                textView.setText(xo6.M0(2131750716, null));
                textView.setTypeface(cn.o());
                this.b.addView(textView, mgf.d(-1, 50.0f, 51, 0.0f, 0.0f, 40.0f, 0.0f));
                j38.e().b(this, j38.r4);
                return;
            }
            if (((vp7) this.t1.get(i)).d()) {
                this.t1.remove(i);
                i--;
            }
            i++;
        }
    }

    public static ArrayList z0(e eVar, vp7 vp7Var, ArrayList arrayList, boolean z, boolean z2) {
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            long longValue = ((Long) arrayList.get(i)).longValue();
            if (km3.B(longValue)) {
                TLRPC.EncryptedChat b1 = eVar.getMessagesController().b1(Integer.valueOf((int) (longValue & 4294967295L)));
                if (b1 != null) {
                    longValue = b1.user_id;
                    if (arrayList2.contains(Long.valueOf(longValue))) {
                        continue;
                    }
                } else {
                    continue;
                }
            }
            if (vp7Var != null) {
                if (z) {
                    if (vp7Var.h.contains(Long.valueOf(longValue))) {
                        continue;
                    }
                } else if (vp7Var.i.contains(Long.valueOf(longValue))) {
                    continue;
                }
            }
            arrayList2.add(Long.valueOf(longValue));
            if (z2) {
                break;
            }
        }
        return arrayList2;
    }

    @Override // i01
    public final boolean A() {
        return false;
    }

    public final void A0(boolean z) {
        Integer num;
        View view = this.p1;
        Object tag = view.getTag();
        if (z) {
            if (tag == null) {
                return;
            } else {
                num = null;
            }
        } else if (tag != null) {
            return;
        } else {
            num = 1;
        }
        view.setTag(num);
        byte b = 0;
        if (z) {
            view.setVisibility(0);
        }
        AnimatorSet animatorSet = this.o1;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.o1 = animatorSet2;
        animatorSet2.playTogether(ObjectAnimator.ofFloat(view, (Property<View, Float>) View.ALPHA, z ? 1.0f : 0.0f));
        this.o1.setDuration(150L);
        this.o1.addListener(new yp4(b, this, z));
        this.o1.start();
    }

    public final void B0() {
        ew ewVar = this.l1;
        int childCount = ewVar.getChildCount();
        View view = this.p1;
        TextView textView = this.n1;
        if (childCount <= 0) {
            int paddingTop = ewVar.getPaddingTop();
            this.q1 = paddingTop;
            ewVar.setTopGlowOffset(paddingTop);
            textView.setTranslationY(this.q1);
            view.setTranslationY(this.q1);
            this.b.invalidate();
            return;
        }
        int i = 0;
        View childAt = ewVar.getChildAt(0);
        eo9 eo9Var = (eo9) ewVar.J(childAt);
        int top = childAt.getTop();
        if (top < 0 || eo9Var == null || eo9Var.b() != 0) {
            A0(true);
        } else {
            A0(false);
            i = top;
        }
        if (this.q1 != i) {
            this.q1 = i;
            ewVar.setTopGlowOffset(i);
            textView.setTranslationY(this.q1);
            view.setTranslationY(this.q1);
            this.b.invalidate();
        }
    }

    @Override // f38
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == j38.r4) {
            cn.e0(this.l1, new ap0((byte) 11));
        }
    }

    @Override // i01, android.app.Dialog, android.content.DialogInterface, vi0
    public final void dismiss() {
        super.dismiss();
        j38.e().n(this, j38.r4);
    }

    @Override // i01
    public final void l0() {
        super.l0();
        ew ewVar = this.l1;
        if (ewVar != null) {
            try {
                int u0 = l8c.u0(l8c.xi, this.K0);
                if (u0 != this.k1) {
                    this.k1 = u0;
                    for (int i = 0; i < ewVar.getChildCount(); i++) {
                        View childAt = ewVar.getChildAt(i);
                        if ((childAt instanceof c01) && ((c01) childAt).getTextView() != null) {
                            ((c01) childAt).getTextView().setEmojiColor(u0);
                        }
                    }
                }
            } catch (Exception e) {
                tk4.g(e, true);
            }
        }
    }
}
