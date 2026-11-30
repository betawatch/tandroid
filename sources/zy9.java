// default package

import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public abstract class zy9 extends FrameLayout implements ap7 {
    public static hd I;
    public final long E;
    public float F;
    public float G;
    public ValueAnimator H;
    public final int a;
    public final e b;
    public final kqb c;
    public final ry9 d;
    public final ox0 e;
    public LinearLayout f;
    public long h;
    public final ArrayList n;
    public final ArrayList r;
    public boolean s;
    public ll0 w;
    public ol0 x;
    public final Paint y;

    public zy9(Context context, e eVar, int i, long j, kqb kqbVar) {
        super(context);
        this.n = new ArrayList();
        this.r = new ArrayList();
        this.y = new Paint(1);
        this.a = i;
        this.b = eVar;
        this.c = kqbVar;
        this.E = j;
        f79.n(kqbVar);
        ry9 ry9Var = new ry9(this, context, kqbVar, (byte) 0);
        this.d = ry9Var;
        ry9Var.setPadding(gl.M(5.66f), 0, gl.M(5.66f), 0);
        ry9Var.setClipToPadding(false);
        a66 a66Var = new a66();
        a66Var.i1(0);
        ry9Var.setLayoutManager(a66Var);
        ox0 ox0Var = new ox0(this, (byte) 9);
        this.e = ox0Var;
        ry9Var.setAdapter(ox0Var);
        ry9Var.setOverScrollMode(2);
        addView(ry9Var, que.c(-1.0f, -1));
        ry9Var.setOnItemClickListener(new jn8(this, i, eVar, (byte) 1));
        ry9Var.setOnItemLongClickListener(new zm((Object) this, i, (Object) eVar, (Object) kqbVar, (byte) 9));
        sy9 sy9Var = new sy9();
        sy9Var.o(t43.h);
        sy9Var.n(320L);
        ry9Var.setItemAnimator(sy9Var);
        ot6.d0(i).b1(false);
        h(false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v0, types: [org.telegram.ui.ActionBar.AlertDialog$Builder] */
    /* JADX WARN: Type inference failed for: r2v16, types: [java.lang.CharSequence] */
    public static void c(Context context, int i, TLRPC.Reaction reaction, kqb kqbVar) {
        SpannableString spannableString;
        e Q = LaunchActivity.Q();
        Activity X = gl.X(context);
        View currentFocus = X != null ? X.getCurrentFocus() : null;
        final byte b = 0;
        boolean z = Q != null && (Q.getFragmentView() instanceof jpa) && ((jpa) Q.getFragmentView()).Q() > gl.M(20.0f);
        hd[] hdVarArr = new hd[1];
        ?? mdVar = z ? new md(0, kqbVar, context) : new AlertDialog$Builder(0, kqbVar, context);
        String J1 = ce7.s1(i).J1(reaction);
        e79 d = e79.d(reaction);
        TextPaint textPaint = new TextPaint();
        textPaint.setTextSize(gl.M(20.0f));
        if (TextUtils.isEmpty(d.f)) {
            SpannableString spannableString2 = new SpannableString("😀");
            spannableString2.setSpan(new gm(d.g, textPaint.getFontMetricsInt()), 0, spannableString2.length(), 17);
            spannableString = spannableString2;
        } else {
            spannableString = yv3.m(d.f, textPaint.getFontMetricsInt(), false, null, 0);
        }
        SpannableStringBuilder append = new SpannableStringBuilder(spannableString).append((CharSequence) "  ").append((CharSequence) sc6.M0(TextUtils.isEmpty(J1) ? 2131745601 : 2131745589, null));
        hd hdVar = mdVar.a;
        hdVar.S = append;
        final ty9 ty9Var = new ty9(context, kqbVar);
        ty9Var.setOnEditorActionListener(new uy9(ty9Var, i, reaction, hdVarArr, currentFocus));
        ot6.d0(i).O(gl.G0(), true);
        ty9Var.setTextSize(1, 18.0f);
        if (J1 == null) {
            J1 = "";
        }
        ty9Var.setText(J1);
        int i2 = pqb.j5;
        nrb.X(ty9Var, i2, kqbVar);
        nrb.l(ty9Var, 34, pqb.Oi, kqbVar);
        ty9Var.setHintText(sc6.M0(2131745602, null));
        ty9Var.setSingleLine(true);
        ty9Var.setFocusable(true);
        ty9Var.setInputType(TLObject.FLAG_14);
        nrb.F(ty9Var, pqb.k6, pqb.l6, pqb.p7, kqbVar);
        ty9Var.setImeOptions(6);
        ty9Var.setBackgroundDrawable(null);
        ty9Var.setPadding(0, 0, gl.M(42.0f), 0);
        LinearLayout j = ck9.j(context, 1);
        TextView textView = new TextView(context);
        nrb.X(textView, i2, kqbVar);
        textView.setTextSize(1, 16.0f);
        textView.setText(sc6.M0(2131745600, null));
        j.addView(textView, que.k(24.0f, 5.0f, 24.0f, 12.0f, -1, -2));
        j.addView(ty9Var, que.k(24.0f, 0.0f, 24.0f, 10.0f, -1, -2));
        mdVar.n(j);
        hdVar.a = gl.M(292.0f);
        mdVar.j(sc6.M0(2131745666, null), new af((Object) ty9Var, i, (Object) reaction, (byte) 15));
        mdVar.g(sc6.M0(2131752562, null), new eu9((byte) 6));
        if (z) {
            I = hdVar;
            hdVarArr[0] = hdVar;
            hdVar.setOnDismissListener(new j41(currentFocus, (byte) 3));
            I.setOnShowListener(new DialogInterface.OnShowListener() { // from class: py9
                @Override // android.content.DialogInterface.OnShowListener
                public final void onShow(DialogInterface dialogInterface) {
                    byte b2 = b;
                    ty9 ty9Var2 = ty9Var;
                    switch (b2) {
                        case 0:
                            ty9Var2.requestFocus();
                            gl.F3(ty9Var2);
                            break;
                        default:
                            ty9Var2.requestFocus();
                            gl.F3(ty9Var2);
                            break;
                    }
                }
            });
            I.q(250L);
        } else {
            hdVarArr[0] = hdVar;
            hdVar.setOnDismissListener(new gn8(ty9Var, (byte) 5));
            final byte b2 = 1;
            hdVarArr[0].setOnShowListener(new DialogInterface.OnShowListener() { // from class: py9
                @Override // android.content.DialogInterface.OnShowListener
                public final void onShow(DialogInterface dialogInterface) {
                    byte b22 = b2;
                    ty9 ty9Var2 = ty9Var;
                    switch (b22) {
                        case 0:
                            ty9Var2.requestFocus();
                            gl.F3(ty9Var2);
                            break;
                        default:
                            ty9Var2.requestFocus();
                            gl.F3(ty9Var2);
                            break;
                    }
                }
            });
            hdVarArr[0].show();
        }
        hdVarArr[0].k0 = false;
        ty9Var.setSelection(ty9Var.getText().length());
    }

    public final boolean a() {
        return !this.r.isEmpty() || this.s;
    }

    public abstract void b(boolean z);

    public final void d(ll0 ll0Var, ol0 ol0Var) {
        this.w = ll0Var;
        this.x = ol0Var;
        float O = gl.O(1.0f);
        Paint paint = this.y;
        paint.setStrokeWidth(O);
        paint.setStyle(Paint.Style.STROKE);
        LinearLayout linearLayout = this.f;
        if (linearLayout != null) {
            jl0 c = ll0Var.c(linearLayout, null, false);
            c.q(awd.o(this.c));
            c.t(gl.M(9.0f), gl.M(15.0f), gl.M(15.0f), gl.M(9.0f));
            c.v(gl.M(5.0f));
            c.r(gl.M(4.0f));
            linearLayout.setBackground(c);
        }
    }

    @Override // ap7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ep7.j3) {
            long longValue = ((Long) objArr[0]).longValue();
            if (longValue == 0 || longValue == this.E) {
                h(true);
                return;
            }
            return;
        }
        if (i == ep7.l4) {
            invalidate();
            gl.e0(this.d, new bm0((byte) 12));
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (this.F < 0.5f) {
            return false;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        LinearLayout linearLayout;
        if (view != this.d || (linearLayout = this.f) == null) {
            return super.drawChild(canvas, view, j);
        }
        if (linearLayout.getAlpha() >= 1.0f) {
            return false;
        }
        canvas.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), (int) ((1.0f - this.f.getAlpha()) * 255.0f), 31);
        boolean drawChild = super.drawChild(canvas, view, j);
        canvas.restore();
        return drawChild;
    }

    public final void e(e79 e79Var, boolean z) {
        ox0 ox0Var = this.e;
        if (e79Var == null) {
            this.h = 0L;
            if (z) {
                f(null);
            }
            ox0Var.f();
            return;
        }
        int i = 0;
        while (true) {
            ArrayList arrayList = this.r;
            if (i >= arrayList.size()) {
                return;
            }
            wy9 wy9Var = (wy9) arrayList.get(i);
            long j = e79Var.h;
            e79 e79Var2 = wy9Var.a;
            long j2 = e79Var2.h;
            if (j == j2) {
                this.h = j2;
                if (z) {
                    f(e79Var2);
                }
                ox0Var.f();
                this.d.y0(i);
                return;
            }
            i++;
        }
    }

    public abstract boolean f(e79 e79Var);

    public final void g(boolean z) {
        ValueAnimator valueAnimator = this.H;
        if (valueAnimator != null) {
            this.H = null;
            valueAnimator.cancel();
        }
        if (z) {
            setVisibility(0);
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.G, z ? 1.0f : 0.0f);
        this.H = ofFloat;
        ofFloat.addUpdateListener(new k69(this, (byte) 12));
        this.H.setInterpolator(t43.h);
        this.H.setDuration(320L);
        this.H.addListener(new dg4((byte) 28, this, z));
        this.H.start();
    }

    public int getCurrentHeight() {
        return (int) (getMeasuredHeight() * this.F);
    }

    public void h(boolean z) {
        boolean z2;
        int i;
        HashSet hashSet = new HashSet();
        ArrayList arrayList = this.n;
        arrayList.clear();
        ArrayList arrayList2 = this.r;
        arrayList.addAll(arrayList2);
        arrayList2.clear();
        int i2 = this.a;
        ce7 s1 = ce7.s1(i2);
        long j = this.E;
        TLRPC.TL_messages_savedReactionsTags H1 = s1.H1(j, false);
        if (H1 != null) {
            int i3 = 0;
            z2 = false;
            while (i3 < H1.tags.size()) {
                TLRPC.TL_savedReactionTag tL_savedReactionTag = H1.tags.get(i3);
                e79 d = e79.d(tL_savedReactionTag.reaction);
                TLRPC.TL_messages_savedReactionsTags tL_messages_savedReactionsTags = H1;
                if (hashSet.contains(Long.valueOf(d.h)) || (j != 0 && tL_savedReactionTag.count <= 0)) {
                    i = i3;
                } else {
                    int i4 = tL_savedReactionTag.count;
                    String J1 = j != 0 ? s1.J1(tL_savedReactionTag.reaction) : tL_savedReactionTag.title;
                    wy9 wy9Var = new wy9();
                    wy9Var.a = d;
                    wy9Var.b = i4;
                    wy9Var.c = J1;
                    wy9Var.d = J1 == null ? -233 : J1.hashCode();
                    i = i3;
                    if (wy9Var.a.h == this.h) {
                        z2 = true;
                    }
                    arrayList2.add(wy9Var);
                    hashSet.add(Long.valueOf(d.h));
                }
                i3 = i + 1;
                H1 = tL_messages_savedReactionsTags;
            }
        } else {
            z2 = false;
        }
        if (!z2 && this.h != 0) {
            this.h = 0L;
            f(null);
        }
        ox0 ox0Var = this.e;
        if (z) {
            zz7.a(new vy9(this), true).c(ox0Var);
        } else {
            ox0Var.f();
        }
        boolean p = pdc.h(i2).p();
        this.s = !p;
        if (p) {
            LinearLayout linearLayout = this.f;
            if (linearLayout != null) {
                if (z) {
                    linearLayout.animate().alpha(0.0f).withEndAction(new d89(this, (byte) 29)).start();
                    return;
                } else {
                    linearLayout.setAlpha(1.0f);
                    this.f.setVisibility(0);
                    return;
                }
            }
            return;
        }
        if (this.f == null) {
            LinearLayout linearLayout2 = new LinearLayout(getContext());
            this.f = linearLayout2;
            linearLayout2.setOnClickListener(new up8(this, (byte) 17));
            this.f.setOrientation(0);
            g1f.b(this.f, 0.03f, 1.25f);
            qy9 qy9Var = new qy9(this, getContext());
            int i5 = pqb.o6;
            kqb kqbVar = this.c;
            nrb.X(qy9Var, i5, kqbVar);
            qy9Var.setTextSize(1, 12.0f);
            qy9Var.setTypeface(gl.o());
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            Drawable mutate = getContext().getResources().getDrawable(R.drawable.msg_mini_lock3).mutate();
            int i6 = pqb.Xc;
            PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
            mutate.setColorFilter(new PorterDuffColorFilter(i6, mode));
            fn2 fn2Var = new fn2(0, mutate);
            fn2Var.s = 0.0f;
            fn2Var.r = 0.0f;
            fn2Var.I = 0.94f;
            fn2Var.J = 0.94f;
            SpannableString spannableString = new SpannableString("l");
            spannableString.setSpan(fn2Var, 0, spannableString.length(), 17);
            spannableStringBuilder.append((CharSequence) spannableString);
            spannableStringBuilder.append((CharSequence) " ").append((CharSequence) sc6.M0(2131754374, null));
            qy9Var.setText(spannableStringBuilder);
            qy9Var.setPadding(gl.M(4.0f), gl.M(4.0f), gl.M(9.0f), gl.M(4.0f));
            TextView textView = new TextView(getContext());
            nrb.X(textView, i5, kqbVar);
            textView.setTextSize(1, 12.0f);
            textView.setTypeface(gl.o());
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(sc6.M0(2131754373, null));
            SpannableString spannableString2 = new SpannableString(">");
            Drawable mutate2 = getContext().getResources().getDrawable(R.drawable.msg_arrowright).mutate();
            mutate2.setColorFilter(new PorterDuffColorFilter(i6, mode));
            fn2 fn2Var2 = new fn2(0, mutate2);
            fn2Var2.I = 0.76f;
            fn2Var2.J = 0.76f;
            fn2Var2.r = -gl.M(1.0f);
            fn2Var2.s = gl.M(1.0f);
            spannableString2.setSpan(fn2Var2, 0, spannableString2.length(), 17);
            spannableStringBuilder2.append((CharSequence) spannableString2);
            textView.setText(spannableStringBuilder2);
            textView.setPadding(gl.M(5.66f), gl.M(4.0f), gl.M(9.0f), gl.M(4.0f));
            this.f.addView(qy9Var, que.r(-2, -2, 16));
            this.f.addView(textView, que.r(-2, -2, 16));
            this.f.setPadding(gl.M(7.0f), 0, 0, 0);
            this.f.setClipToPadding(false);
            addView(this.f, que.d(-2, -1.0f, 19, 5.0f, 0.0f, 5.0f, 0.0f));
        }
        if (z) {
            return;
        }
        this.f.setVisibility(0);
        this.f.setAlpha(0.0f);
        this.f.animate().alpha(1.0f).start();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        int i = this.a;
        ep7.f(i).b(this, ep7.j3);
        ep7.f(i).b(this, ep7.l4);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int i = this.a;
        ep7.f(i).n(this, ep7.j3);
        ep7.f(i).n(this, ep7.l4);
    }

    public void setShown(float f) {
        this.F = f;
        ry9 ry9Var = this.d;
        ry9Var.setPivotX(ry9Var.getWidth() / 2.0f);
        ry9Var.setPivotY(0.0f);
        ry9Var.setScaleX(gl.S1(0.8f, 1.0f, f));
        ry9Var.setScaleY(gl.S1(0.8f, 1.0f, f));
        setAlpha(f);
        invalidate();
    }
}
