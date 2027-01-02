// default package

import android.animation.AnimatorSet;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.graphics.drawable.BitmapDrawable;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class zga extends FrameLayout {
    public final vf0 a;
    public final TextView b;
    public final na8 c;
    public final View d;
    public final cg2 e;
    public final FrameLayout f;
    public AnimatorSet h;
    public n57 n;
    public final /* synthetic */ cha r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zga(cha chaVar, Context context) {
        super(context);
        this.r = chaVar;
        setWillNotDraw(false);
        FrameLayout frameLayout = new FrameLayout(context);
        this.f = frameLayout;
        addView(frameLayout, f2i.c(-1.0f, -1));
        vf0 vf0Var = new vf0(context);
        this.a = vf0Var;
        vf0Var.getImageReceiver().J0 = true;
        vf0Var.getImageReceiver().K0 = true;
        frameLayout.addView(vf0Var, f2i.c(-1.0f, -1));
        na8 na8Var = new na8(context, (byte) 1);
        na8Var.b = new RectF();
        this.c = na8Var;
        na8Var.setWillNotDraw(false);
        na8Var.setPadding(pm.M(5.0f), 0, pm.M(5.0f), 0);
        frameLayout.addView(na8Var, f2i.d(-2, 17.0f, 83, 4.0f, 0.0f, 0.0f, 4.0f));
        ImageView imageView = new ImageView(context);
        imageView.setImageResource(R.drawable.play_mini_video);
        na8Var.addView(imageView, f2i.e(-2, -2, 19));
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setTextColor(-1);
        textView.setTypeface(pm.o());
        textView.setTextSize(1, 12.0f);
        textView.setImportantForAccessibility(2);
        na8Var.addView(textView, f2i.d(-2, -2.0f, 19, 13.0f, -0.7f, 0.0f, 0.0f));
        View view = new View(context);
        this.d = view;
        view.setBackgroundDrawable(eve.L0(false));
        addView(view, f2i.c(-1.0f, -1));
        cg2 cg2Var = new cg2(21, null, context);
        this.e = cg2Var;
        cg2Var.setVisibility(4);
        cg2Var.b(-1, eve.ui, eve.e7);
        cg2Var.setDrawUnchecked(false);
        cg2Var.setDrawBackgroundAsArc(1);
        addView(cg2Var, f2i.d(24, 24.0f, 53, 0.0f, 1.0f, 1.0f, 0.0f));
    }

    @Override // android.view.View
    public final void clearAnimation() {
        super.clearAnimation();
        AnimatorSet animatorSet = this.h;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.h = null;
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        if (!this.e.a.q) {
            vf0 vf0Var = this.a;
            if (vf0Var.getImageReceiver().A() && vf0Var.getImageReceiver().l1 == 1.0f && !PhotoViewer.Q0(this.n)) {
                return;
            }
        }
        canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), this.r.n);
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        if (this.n.R3()) {
            accessibilityNodeInfo.setText(md6.M0(2131753915, null));
        } else if (n57.Z4(this.n.k)) {
            accessibilityNodeInfo.setText(md6.M0(2131753886, null) + ", " + md6.z((int) this.n.P0()));
        } else {
            accessibilityNodeInfo.setText(md6.M0(2131753901, null));
        }
        if (this.e.a.q) {
            accessibilityNodeInfo.setCheckable(true);
            accessibilityNodeInfo.setChecked(true);
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        this.d.drawableHotspotChanged(motionEvent.getX(), motionEvent.getY());
        return super.onTouchEvent(motionEvent);
    }

    public void setMessageObject(n57 n57Var) {
        qnc qncVar;
        this.n = n57Var;
        this.a.getImageReceiver().t0(!PhotoViewer.Q0(n57Var), false);
        if (!TextUtils.isEmpty(rd7.w1(this.r.s).I1(n57Var.k.restriction_reason))) {
            this.c.setVisibility(4);
            this.a.setImageResource(R.drawable.photo_placeholder_in);
            return;
        }
        if (n57.Z4(n57Var.k)) {
            this.c.setVisibility(0);
            this.b.setText(pm.h0((int) n57Var.P0(), false, false));
            dsb I0 = n57Var.I0();
            qnc y = sc4.y(I0.thumbs, 50, false, null, false);
            qnc y2 = sc4.y(I0.thumbs, jq7.q5, false, null, false);
            qncVar = y != y2 ? y2 : null;
            if (y == null) {
                this.a.setImageResource(R.drawable.photo_placeholder_in);
                return;
            }
            BitmapDrawable bitmapDrawable = n57Var.I1;
            vf0 vf0Var = this.a;
            if (bitmapDrawable != null) {
                vf0Var.n(vo5.c(qncVar, I0), "100_100", null, n57Var.I1, n57Var);
                return;
            } else {
                vf0Var.l(vo5.c(qncVar, I0), "100_100", vo5.c(y, I0), "b", a.b.getResources().getDrawable(R.drawable.photo_placeholder_in), null, 0, n57Var);
                return;
            }
        }
        fec fecVar = n57Var.k.media;
        if (!(fecVar instanceof zec) || fecVar.photo == null || n57Var.p0.isEmpty()) {
            this.c.setVisibility(4);
            this.a.setImageResource(R.drawable.photo_placeholder_in);
            return;
        }
        this.c.setVisibility(4);
        qnc y3 = sc4.y(n57Var.p0, 50, false, null, false);
        qnc y4 = sc4.y(n57Var.p0, jq7.q5, false, y3, false);
        if (!n57Var.z0 && !cr3.q(this.r.s).d(n57Var)) {
            BitmapDrawable bitmapDrawable2 = n57Var.I1;
            vf0 vf0Var2 = this.a;
            if (bitmapDrawable2 != null) {
                vf0Var2.l(null, null, null, null, bitmapDrawable2, null, 0, n57Var);
                return;
            } else {
                vf0Var2.l(null, null, vo5.f(y3, n57Var.n0), "b", a.b.getResources().getDrawable(R.drawable.photo_placeholder_in), null, 0, n57Var);
                return;
            }
        }
        qncVar = y4 != y3 ? y3 : null;
        BitmapDrawable bitmapDrawable3 = n57Var.I1;
        vf0 vf0Var3 = this.a;
        if (bitmapDrawable3 != null) {
            ImageReceiver imageReceiver = vf0Var3.getImageReceiver();
            vo5 f = vo5.f(y4, n57Var.n0);
            long j = 0;
            BitmapDrawable bitmapDrawable4 = n57Var.I1;
            if (y4 != null) {
                j = y4.size;
            }
            imageReceiver.X(f, "100_100", null, null, bitmapDrawable4, j, null, n57Var, n57.h6(n57Var.k) ? 2 : 1);
            return;
        }
        long j2 = 0;
        ImageReceiver imageReceiver2 = vf0Var3.getImageReceiver();
        vo5 f2 = vo5.f(y4, n57Var.n0);
        vo5 f3 = vo5.f(qncVar, n57Var.n0);
        if (y4 != null) {
            j2 = y4.size;
        }
        imageReceiver2.X(f2, "100_100", f3, "b", null, j2, null, n57Var, n57.h6(n57Var.k) ? 2 : 1);
    }
}
