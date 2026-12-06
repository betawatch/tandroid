// default package

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.text.Layout;
import android.util.Property;
import android.view.MotionEvent;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.o;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class wu extends FrameLayout implements stb, kvb {
    public AnimatorSet E;
    public final boolean F;
    public TL_iv.pageBlockChannel G;
    public int a;
    public final gn5 b;
    public final vx c;
    public final yy2 d;
    public final TextView e;
    public final ImageView f;
    public byte h;
    public tw n;
    public int r;
    public final int s;
    public final int w;
    public int x;
    public final Paint y;

    /* JADX WARN: Multi-variable type inference failed */
    public wu(Context context, gn5 gn5Var, vx vxVar, int i) {
        super(context);
        this.s = ul.M(18.0f);
        this.w = ul.M(11.0f);
        this.b = gn5Var;
        this.c = vxVar;
        setWillNotDraw(false);
        this.y = new Paint();
        this.F = i;
        TextView textView = new TextView(context);
        this.e = textView;
        textView.setTextSize(1, 14.0f);
        textView.setTypeface(ul.o());
        textView.setText(fg6.M0(2131752362, null));
        textView.setGravity(19);
        addView(textView, n0f.e(-2, 39, 53));
        textView.setOnClickListener(new t(this, gn5Var, (byte) 18));
        ImageView imageView = new ImageView(context);
        this.f = imageView;
        imageView.setImageResource(R.drawable.list_check);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        addView(imageView, n0f.e(39, 39, 53));
        yy2 yy2Var = new yy2(context, 0);
        this.d = yy2Var;
        addView(yy2Var, n0f.e(39, 39, 53));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void a(int i, boolean z) {
        AnimatorSet animatorSet = this.E;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        this.h = i;
        ImageView imageView = this.f;
        yy2 yy2Var = this.d;
        TextView textView = this.e;
        if (!z) {
            textView.setAlpha(i == 0 ? 1.0f : 0.0f);
            textView.setScaleX(i == 0 ? 1.0f : 0.1f);
            textView.setScaleY(i == 0 ? 1.0f : 0.1f);
            yy2Var.setAlpha(i == 1 ? 1.0f : 0.0f);
            yy2Var.setScaleX(i == 1 ? 1.0f : 0.1f);
            yy2Var.setScaleY(i == 1 ? 1.0f : 0.1f);
            imageView.setAlpha(i == 2 ? 1.0f : 0.0f);
            imageView.setScaleX(i == 2 ? 1.0f : 0.1f);
            imageView.setScaleY(i == 2 ? 1.0f : 0.1f);
            return;
        }
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.E = animatorSet2;
        float[] fArr = {i == 0 ? 1.0f : 0.0f};
        Property property = View.ALPHA;
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(textView, (Property<TextView, Float>) property, fArr);
        float[] fArr2 = {i == 0 ? 1.0f : 0.1f};
        Property property2 = View.SCALE_X;
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(textView, (Property<TextView, Float>) property2, fArr2);
        float f = i == 0 ? 1.0f : 0.1f;
        Property property3 = View.SCALE_Y;
        animatorSet2.playTogether(ofFloat, ofFloat2, ObjectAnimator.ofFloat(textView, (Property<TextView, Float>) property3, f), ObjectAnimator.ofFloat(yy2Var, (Property<yy2, Float>) property, i == 1 ? 1.0f : 0.0f), ObjectAnimator.ofFloat(yy2Var, (Property<yy2, Float>) property2, i == 1 ? 1.0f : 0.1f), ObjectAnimator.ofFloat(yy2Var, (Property<yy2, Float>) property3, i == 1 ? 1.0f : 0.1f), ObjectAnimator.ofFloat(imageView, (Property<ImageView, Float>) property, i == 2 ? 1.0f : 0.0f), ObjectAnimator.ofFloat(imageView, (Property<ImageView, Float>) property2, i == 2 ? 1.0f : 0.1f), ObjectAnimator.ofFloat(imageView, (Property<ImageView, Float>) property3, i == 2 ? 1.0f : 0.1f));
        this.E.setDuration(150L);
        this.E.start();
    }

    @Override // kvb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(svb.M6));
        hashSet.add(Integer.valueOf(svb.J6));
        hashSet.add(Integer.valueOf(svb.y6));
    }

    @Override // stb
    public final void j(ArrayList arrayList) {
        tw twVar = this.n;
        if (twVar != null) {
            arrayList.add(twVar);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        tw twVar = this.n;
        if (twVar != null) {
            twVar.k(this);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        tw twVar = this.n;
        if (twVar != null) {
            twVar.h(this);
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        if (this.G != null) {
            canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), ul.M(39.0f), this.y);
            tw twVar = this.n;
            if (twVar == null || twVar.d.getLineCount() <= 0) {
                return;
            }
            canvas.save();
            int i = this.w;
            int i2 = this.s;
            vx vxVar = this.c;
            if (vxVar == null || !vxVar.H) {
                canvas.translate(i2, i);
            } else {
                canvas.translate((getMeasuredWidth() - this.n.d.getLineWidth(0)) - i2, i);
            }
            if (!this.F) {
                o.s(this.b, canvas, this, 0);
            }
            this.n.d(canvas, this);
            canvas.restore();
        }
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setEnabled(true);
        tw twVar = this.n;
        if (twVar == null) {
            return;
        }
        accessibilityNodeInfo.setText(o.f(2131754900, o.g(this.b, this.c, twVar)));
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        this.f.layout(((this.r / 2) + this.x) - ul.M(19.0f), 0, ul.M(20.0f) + (this.r / 2) + this.x, ul.M(39.0f));
        this.d.layout(((this.r / 2) + this.x) - ul.M(19.0f), 0, ul.M(20.0f) + (this.r / 2) + this.x, ul.M(39.0f));
        int i5 = this.x;
        TextView textView = this.e;
        textView.layout(i5, 0, textView.getMeasuredWidth() + i5, textView.getMeasuredHeight());
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        setMeasuredDimension(size, ul.M(48.0f));
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_31);
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(ul.M(39.0f), TLObject.FLAG_30);
        TextView textView = this.e;
        textView.measure(makeMeasureSpec, makeMeasureSpec2);
        this.r = textView.getMeasuredWidth();
        this.d.measure(View.MeasureSpec.makeMeasureSpec(ul.M(39.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(ul.M(39.0f), TLObject.FLAG_30));
        this.f.measure(View.MeasureSpec.makeMeasureSpec(ul.M(39.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(ul.M(39.0f), TLObject.FLAG_30));
        TL_iv.pageBlockChannel pageblockchannel = this.G;
        if (pageblockchannel != null) {
            String str = pageblockchannel.channel.title;
            int M = (size - ul.M(52.0f)) - this.r;
            TL_iv.pageBlockChannel pageblockchannel2 = this.G;
            Layout.Alignment[] alignmentArr = d8b.a;
            this.n = o.n(this.b, this, str, null, M, this.w, pageblockchannel2, alignmentArr.length >= 5 ? alignmentArr[3] : Layout.Alignment.ALIGN_NORMAL, 1, this.c);
            int i3 = this.s;
            vx vxVar = this.c;
            if (vxVar == null || !vxVar.H) {
                this.x = (getMeasuredWidth() - i3) - this.r;
            } else {
                this.x = i3;
            }
            tw twVar = this.n;
            if (twVar != null) {
                twVar.s = i3;
                twVar.w = this.w;
            }
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.F) {
            return super.onTouchEvent(motionEvent);
        }
        return o.i(this.b, this.c, motionEvent, this, this.n, this.s, this.w) || super.onTouchEvent(motionEvent);
    }

    public void setBlock(TL_iv.pageBlockChannel pageblockchannel) {
        wu wuVar;
        this.G = pageblockchannel;
        boolean z = this.F;
        ImageView imageView = this.f;
        Paint paint = this.y;
        TextView textView = this.e;
        gn5 gn5Var = this.b;
        if (z) {
            textView.setTextColor(-1);
            paint.setColor(2130706432);
            imageView.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.MULTIPLY));
        } else {
            int i = svb.M6;
            o oVar = (o) gn5Var;
            oVar.getClass();
            int x0 = svb.x0(null, i, false);
            int red = Color.red(x0);
            int green = Color.green(x0);
            int blue = Color.blue(x0);
            oVar.getClass();
            textView.setTextColor(svb.x0(null, svb.J6, false));
            paint.setColor(Color.argb(34, red, green, blue));
            oVar.getClass();
            this.a = svb.x0(null, svb.y6, false);
            imageView.setColorFilter(new PorterDuffColorFilter(this.a, PorterDuff.Mode.MULTIPLY));
        }
        TLRPC.Chat M0 = qh7.s1(((o) gn5Var).Y).M0(Long.valueOf(pageblockchannel.channel.id));
        if (M0 == null || M0.min) {
            TLRPC.Chat chat = pageblockchannel.channel;
            if (gn5Var.r || !se2.t0(chat)) {
                wuVar = this;
            } else {
                gn5Var.r = true;
                int i2 = ((o) gn5Var).Y;
                TLRPC.TL_contacts_resolveUsername tL_contacts_resolveUsername = new TLRPC.TL_contacts_resolveUsername();
                tL_contacts_resolveUsername.username = chat.username;
                wuVar = this;
                ConnectionsManager.getInstance(i2).sendRequest(tL_contacts_resolveUsername, new zh((Object) gn5Var, (Object) this.c, i2, (Object) wuVar, (byte) 1));
            }
            wuVar.a(1, false);
        } else {
            gn5Var.n = M0;
            if (!M0.left || M0.kicked) {
                a(4, false);
            } else {
                a(0, false);
            }
            wuVar = this;
        }
        wuVar.requestLayout();
    }

    @Override // kvb
    public final void updateColors() {
        TextView textView;
        ImageView imageView;
        Paint paint;
        try {
            if (this.F || this.G == null || this.b == null || (textView = this.e) == null || (imageView = this.f) == null || (paint = this.y) == null) {
                return;
            }
            int x0 = svb.x0(null, svb.M6, false);
            textView.setTextColor(svb.x0(null, svb.J6, false));
            paint.setColor(Color.argb(34, Color.red(x0), Color.green(x0), Color.blue(x0)));
            int x02 = svb.x0(null, svb.y6, false);
            if (x02 != this.a) {
                this.a = x02;
                imageView.setColorFilter(new PorterDuffColorFilter(x02, PorterDuff.Mode.MULTIPLY));
            }
            invalidate();
        } catch (Exception e) {
            if4.g(e, true);
        }
    }
}
