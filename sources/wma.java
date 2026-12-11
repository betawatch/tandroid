// default package

import android.animation.TimeInterpolator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.transition.ChangeBounds;
import android.transition.Fade;
import android.transition.TransitionManager;
import android.transition.TransitionSet;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.io.File;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashSet;
import java.util.Locale;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.webrtc.MediaStreamTrack;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class wma extends FrameLayout implements bwb, ss3 {
    public final int E;
    public ca7 F;
    public boolean G;
    public boolean H;
    public final byte I;
    public final SpannableStringBuilder J;
    public CharSequence K;
    public final z99 L;
    public final ewb M;
    public ao4 N;
    public long O;
    public boolean P;
    public float Q;
    public boolean R;
    public float S;
    public final ImageView a;
    public final uc0 b;
    public final TextView c;
    public final TextView d;
    public final zm e;
    public final ca9 f;
    public final fa6 h;
    public final mi2 n;
    public final TextView r;
    public final TextView s;
    public boolean w;
    public boolean x;
    public final int y;

    /* JADX WARN: Multi-variable type inference failed */
    public wma(int i, ewb ewbVar, Context context) {
        super(context);
        float f;
        this.w = true;
        int i2 = djc.t0;
        this.y = i2;
        this.S = 1.0f;
        this.M = ewbVar;
        this.I = i;
        this.E = us3.q(i2).k();
        ImageView imageView = new ImageView(context);
        this.a = imageView;
        boolean z = jh6.a0;
        if (i == 1) {
            addView(imageView, b1f.d(42, 42.0f, (z ? 5 : 3) | 48, z ? 0.0f : 15.0f, 12.0f, z ? 15.0f : 0.0f, 0.0f));
        } else {
            addView(imageView, b1f.d(40, 40.0f, (z ? 5 : 3) | 48, z ? 0.0f : 12.0f, 8.0f, z ? 12.0f : 0.0f, 0.0f));
        }
        TextView textView = new TextView(context);
        this.d = textView;
        ah4.w(textView, jwb.qj, ewbVar, 1, 14.0f);
        textView.setLines(1);
        textView.setMaxLines(1);
        textView.setSingleLine(true);
        textView.setGravity(17);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        textView.setImportantForAccessibility(2);
        boolean z2 = jh6.a0;
        if (i == 1) {
            addView(textView, b1f.d(32, -2.0f, (z2 ? 5 : 3) | 48, z2 ? 0.0f : 20.0f, 28.0f, z2 ? 20.0f : 0.0f, 0.0f));
        } else {
            addView(textView, b1f.d(32, -2.0f, (z2 ? 5 : 3) | 48, z2 ? 0.0f : 16.0f, 22.0f, z2 ? 16.0f : 0.0f, 0.0f));
        }
        uc0 uc0Var = new uc0((byte) 9, context, this);
        this.b = uc0Var;
        uc0Var.setRoundRadius(am.M(4.0f));
        boolean z3 = jh6.a0;
        if (i == 1) {
            addView(uc0Var, b1f.d(42, 42.0f, (z3 ? 5 : 3) | 48, z3 ? 0.0f : 16.0f, 12.0f, z3 ? 16.0f : 0.0f, 0.0f));
        } else {
            addView(uc0Var, b1f.d(40, 40.0f, (z3 ? 5 : 3) | 48, z3 ? 0.0f : 12.0f, 8.0f, z3 ? 12.0f : 0.0f, 0.0f));
        }
        TextView textView2 = new TextView(context);
        this.c = textView2;
        int i3 = jwb.G6;
        ah4.w(textView2, i3, ewbVar, 1, 16.0f);
        textView2.setEllipsize(truncateAt);
        textView2.setGravity((jh6.a0 ? 5 : 3) | 16);
        if (i == 1) {
            textView2.setLines(1);
            textView2.setMaxLines(1);
            textView2.setSingleLine(true);
            boolean z4 = jh6.a0;
            addView(textView2, b1f.d(-1, -2.0f, (z4 ? 5 : 3) | 48, z4 ? 8.0f : 72.0f, 9.0f, z4 ? 72.0f : 8.0f, 0.0f));
            f = 14.0f;
        } else if (i == 2) {
            LinearLayout j = gp9.j(context, 0);
            boolean z5 = jh6.a0;
            addView(j, b1f.d(-1, -2.0f, (z5 ? 5 : 3) | 48, z5 ? 16.0f : 72.0f, 5.0f, z5 ? 72.0f : 16.0f, 0.0f));
            TextView textView3 = new TextView(context);
            this.r = textView3;
            hxb.X(textView3, jwb.A6, ewbVar);
            textView3.setTextSize(1, 14.0f);
            f = 14.0f;
            if (jh6.a0) {
                j.addView(textView3, b1f.l(0.0f, -2, -2));
                j.addView(textView2, b1f.m(1.0f, -2, -2, 0, 4, 0));
            } else {
                j.addView(textView2, b1f.l(1.0f, -2, -2));
                j.addView(textView3, b1f.m(0.0f, -2, -2, 4, 0, 0));
            }
            textView2.setMaxLines(2);
            TextView textView4 = new TextView(context);
            this.s = textView4;
            hxb.X(textView4, i3, ewbVar);
            textView4.setLines(1);
            textView4.setMaxLines(1);
            textView4.setSingleLine(true);
            textView4.setEllipsize(truncateAt);
            textView4.setGravity((jh6.a0 ? 5 : 3) | 16);
            textView4.setTextSize(1, 13.0f);
            boolean z6 = jh6.a0;
            addView(textView4, b1f.d(-1, -2.0f, (z6 ? 5 : 3) | 48, z6 ? 8.0f : 72.0f, 30.0f, z6 ? 72.0f : 8.0f, 0.0f));
            textView4.setVisibility(8);
        } else {
            f = 14.0f;
            textView2.setMaxLines(1);
            boolean z7 = jh6.a0;
            addView(textView2, b1f.d(-1, -2.0f, (z7 ? 5 : 3) | 48, z7 ? 8.0f : 72.0f, 5.0f, z7 ? 72.0f : 8.0f, 0.0f));
        }
        z99 z99Var = new z99(R.raw.download_arrow, am.M(f), am.M(f), true, null);
        this.L = z99Var;
        ca9 ca9Var = new ca9(context);
        this.f = ca9Var;
        ca9Var.setAnimation(z99Var);
        ca9Var.setVisibility(4);
        int i4 = jwb.xi;
        hxb.s(ca9Var, i4, ewbVar, PorterDuff.Mode.SRC_IN);
        boolean z8 = jh6.a0;
        if (i == 1) {
            addView(ca9Var, b1f.d(14, 14.0f, (z8 ? 5 : 3) | 48, z8 ? 8.0f : 70.0f, 37.0f, z8 ? 72.0f : 8.0f, 0.0f));
        } else {
            addView(ca9Var, b1f.d(14, 14.0f, (z8 ? 5 : 3) | 48, z8 ? 8.0f : 70.0f, 33.0f, z8 ? 72.0f : 8.0f, 0.0f));
        }
        zm zmVar = new zm(context);
        this.e = zmVar;
        hxb.X(zmVar, jwb.A6, ewbVar);
        zmVar.setLines(1);
        zmVar.setMaxLines(1);
        zmVar.setSingleLine(true);
        zmVar.setEllipsize(truncateAt);
        zmVar.setGravity((jh6.a0 ? 5 : 3) | 16);
        ru7.i(zmVar);
        if (i == 1) {
            zmVar.setTextSize(1, 13.0f);
            boolean z9 = jh6.a0;
            addView(zmVar, b1f.d(-1, -2.0f, (z9 ? 5 : 3) | 48, z9 ? 8.0f : 72.0f, 34.0f, z9 ? 72.0f : 8.0f, 0.0f));
        } else {
            zmVar.setTextSize(1, 13.0f);
            boolean z10 = jh6.a0;
            addView(zmVar, b1f.d(-1, -2.0f, (z10 ? 5 : 3) | 48, z10 ? 8.0f : 72.0f, 30.0f, z10 ? 72.0f : 8.0f, 0.0f));
        }
        fa6 fa6Var = new fa6(context);
        this.h = fa6Var;
        fa6Var.setProgressColor(jwb.w0(i4, ewbVar));
        boolean z11 = jh6.a0;
        addView(fa6Var, b1f.d(-1, 2.0f, (z11 ? 5 : 3) | 48, z11 ? 0.0f : 72.0f, 54.0f, z11 ? 72.0f : 0.0f, 0.0f));
        mi2 mi2Var = new mi2(21, ewbVar, context);
        this.n = mi2Var;
        mi2Var.setVisibility(4);
        mi2Var.b(-1, jwb.d6, jwb.k7);
        mi2Var.setDrawUnchecked(false);
        mi2Var.setDrawBackgroundAsArc(2);
        boolean z12 = jh6.a0;
        if (i == 1) {
            addView(mi2Var, b1f.d(24, 24.0f, (z12 ? 5 : 3) | 48, z12 ? 0.0f : 38.0f, 36.0f, z12 ? 38.0f : 0.0f, 0.0f));
        } else {
            addView(mi2Var, b1f.d(24, 24.0f, (z12 ? 5 : 3) | 48, z12 ? 0.0f : 33.0f, 28.0f, z12 ? 33.0f : 0.0f, 0.0f));
        }
        if (i == 2) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(".");
            this.J = spannableStringBuilder;
            spannableStringBuilder.setSpan(new wr3(), 0, 1, 0);
        }
    }

    @Override // ss3
    public final void C(boolean z) {
        f(true);
        this.O = 0L;
        e();
    }

    @Override // ss3
    public final void O(String str) {
        this.h.a(true, 1.0f);
        f(true);
        this.O = 0L;
        e();
    }

    public final void a(Canvas canvas) {
        if (this.x) {
            canvas.drawLine(am.M(72.0f), getHeight() - 1, getWidth() - getPaddingRight(), getHeight() - 1, jwb.V0("paintDivider", this.M));
        }
    }

    public final void b(boolean z, boolean z2) {
        mi2 mi2Var = this.n;
        if (mi2Var.getVisibility() != 0) {
            mi2Var.setVisibility(0);
        }
        mi2Var.a(z, z2);
    }

    public final void c(ca7 ca7Var, boolean z) {
        String str;
        String str2;
        String str3;
        String str4;
        ca7 ca7Var2 = this.F;
        boolean z2 = (ca7Var2 == null || ca7Var == null || ca7Var2.f1() == ca7Var.f1()) ? false : true;
        this.x = z;
        this.F = ca7Var;
        this.H = false;
        this.G = false;
        if (!z2) {
            this.O = 0L;
        }
        TLRPC.Document F0 = ca7Var.F0();
        TextView textView = this.c;
        TextView textView2 = this.s;
        ImageView imageView = this.a;
        TextView textView3 = this.d;
        uc0 uc0Var = this.b;
        if (F0 != null) {
            if (ca7Var.J3()) {
                str = null;
                for (int i = 0; i < F0.attributes.size(); i++) {
                    TLRPC.DocumentAttribute documentAttribute = F0.attributes.get(i);
                    if ((documentAttribute instanceof TLRPC.TL_documentAttributeAudio) && (((str3 = documentAttribute.performer) != null && str3.length() != 0) || ((str4 = documentAttribute.title) != null && str4.length() != 0))) {
                        str = ca7Var.x1(true) + " - " + ca7Var.z1(true);
                    }
                }
            } else {
                str = null;
            }
            String C = (ca7.L4(ca7Var.k) || (ca7Var.k.media instanceof TLRPC.TL_messageMediaPhoto) || ca7.t3(F0, false)) ? null : gf4.C(F0);
            if (TextUtils.isEmpty(C) && (str2 = F0.mime_type) != null) {
                C = str2.startsWith(MediaStreamTrack.VIDEO_TRACK_KIND) ? ca7.t3(F0, false) ? jh6.M0(2131753956, null) : jh6.M0(2131753918, null) : F0.mime_type.startsWith("image") ? ca7.t3(F0, false) ? jh6.M0(2131753956, null) : jh6.M0(2131753933, null) : F0.mime_type.startsWith(MediaStreamTrack.AUDIO_TRACK_KIND) ? jh6.M0(2131753967, null) : jh6.M0(2131753960, null);
            }
            String str5 = str == null ? C : str;
            ArrayList arrayList = ca7Var.a2;
            ewb ewbVar = this.M;
            CharSequence y1 = am.y1(str5, arrayList, ewbVar);
            if (y1 != null) {
                textView.setText(y1);
            } else {
                textView.setText(str5);
            }
            imageView.setVisibility(0);
            textView3.setVisibility(0);
            imageView.setImageResource(am.o1(C, false));
            int lastIndexOf = C.lastIndexOf(46);
            textView3.setText(lastIndexOf != -1 ? C.substring(lastIndexOf + 1).toLowerCase() : "");
            TLRPC.PhotoSize x = gf4.x(F0.thumbs, ru7.q5, false, null, false);
            TLRPC.PhotoSize x2 = gf4.x(F0.thumbs, 40, false, null, false);
            if (x2 == x) {
                x = null;
            }
            if ((x2 instanceof TLRPC.TL_photoSizeEmpty) || x2 == null) {
                uc0Var.setVisibility(4);
                uc0Var.setImageBitmap(null);
                textView3.setAlpha(1.0f);
                imageView.setAlpha(1.0f);
            } else {
                uc0Var.getImageReceiver().G0 = x == null;
                uc0Var.getImageReceiver().H0 = x == null;
                uc0Var.setVisibility(0);
                if (ca7Var.I1 != null) {
                    uc0Var.l(vs5.c(x, F0), "40_40", null, null, ca7Var.I1, null, 1, ca7Var);
                } else {
                    uc0Var.i(1, 0L, vs5.c(x, F0), vs5.c(x2, F0), ca7Var, "40_40", "40_40_b", null);
                }
            }
            e();
            if (ca7Var.s2() && !TextUtils.isEmpty(this.F.k.message)) {
                CharSequence y12 = am.y1(this.F.k.message.replace("\n", " ").replaceAll(" +", " ").trim(), this.F.a2, ewbVar);
                this.K = y12;
                if (textView2 != null) {
                    textView2.setVisibility(y12 == null ? 8 : 0);
                }
            } else if (textView2 != null) {
                textView2.setVisibility(8);
            }
        } else {
            textView.setText("");
            textView3.setText("");
            this.e.setText("");
            imageView.setVisibility(0);
            textView3.setVisibility(0);
            textView3.setAlpha(1.0f);
            imageView.setAlpha(1.0f);
            uc0Var.setVisibility(4);
            uc0Var.setImageBitmap(null);
            this.K = null;
            if (textView2 != null) {
                textView2.setVisibility(8);
            }
        }
        setWillNotDraw(!this.x);
        this.h.a(false, 0.0f);
        f(z2);
    }

    public final void d(String str, String str2, String str3, String str4, int i, boolean z) {
        int i2;
        int i3;
        this.c.setText(str);
        this.e.setText(str2);
        TextView textView = this.d;
        if (str3 != null) {
            textView.setVisibility(0);
            textView.setText(str3.toLowerCase());
        } else {
            textView.setVisibility(4);
        }
        this.x = z;
        ImageView imageView = this.a;
        if (i == 0) {
            imageView.setImageResource(am.o1(str, false));
            imageView.setVisibility(0);
        } else {
            imageView.setVisibility(4);
        }
        byte b = this.I;
        uc0 uc0Var = this.b;
        if (str4 == null) {
            if (i == 0) {
                textView.setAlpha(1.0f);
                imageView.setAlpha(1.0f);
                if (b != 3) {
                    uc0Var.setImageBitmap(null);
                    uc0Var.setVisibility(4);
                }
                setWillNotDraw(!this.x);
            }
            zo2 M = jwb.M(am.M(42.0f), i);
            if (i == R.drawable.files_storage) {
                i2 = jwb.na;
                i3 = jwb.ia;
            } else if (i == R.drawable.files_gallery) {
                i2 = jwb.la;
                i3 = jwb.ia;
            } else if (i == R.drawable.files_music) {
                i2 = jwb.ka;
                i3 = jwb.ia;
            } else if (i == R.drawable.files_internal) {
                i2 = jwb.ja;
                i3 = jwb.ia;
            } else {
                i2 = jwb.pj;
                i3 = jwb.oj;
            }
            ewb ewbVar = this.M;
            jwb.B1(M, jwb.w0(i2, ewbVar), false);
            jwb.B1(M, jwb.w0(i3, ewbVar), true);
            uc0Var.setImageDrawable(M);
        } else if (b != 3) {
            uc0Var.p(str4, "42_42", null);
        }
        uc0Var.setVisibility(0);
        setWillNotDraw(!this.x);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        if (this.S == 1.0f || this.N == null) {
            super.dispatchDraw(canvas);
            a(canvas);
        } else {
            canvas.saveLayerAlpha(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), (int) ((1.0f - this.S) * 255.0f), 31);
            this.N.setViewType(3);
            this.N.updateColors();
            this.N.f();
            this.N.draw(canvas);
            canvas.restore();
            canvas.saveLayerAlpha(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), (int) (this.S * 255.0f), 31);
            super.dispatchDraw(canvas);
            a(canvas);
            canvas.restore();
        }
        boolean z = this.P;
        float f = this.Q;
        if (z) {
            if (f != 1.0f) {
                this.Q = f + 0.10666667f;
                invalidate();
            }
        } else {
            if (f == 0.0f) {
                return;
            }
            if (f != 0.0f) {
                this.Q = f - 0.10666667f;
                invalidate();
            }
        }
        this.Q = Utilities.i(this.Q, 1.0f, 0.0f);
        int measuredWidth = (getMeasuredWidth() - am.M(12.0f)) - jwb.Y0.getIntrinsicWidth();
        int measuredHeight = (getMeasuredHeight() - jwb.Y0.getIntrinsicHeight()) >> 1;
        canvas.save();
        float f2 = this.Q;
        canvas.scale(f2, f2, (jwb.Y0.getIntrinsicWidth() / 2.0f) + measuredWidth, (jwb.Y0.getIntrinsicHeight() / 2.0f) + measuredHeight);
        Drawable drawable = jwb.Y0;
        drawable.setBounds(measuredWidth, measuredHeight, drawable.getIntrinsicWidth() + measuredWidth, jwb.Y0.getIntrinsicHeight() + measuredHeight);
        jwb.Y0.draw(canvas);
        canvas.restore();
    }

    public final void e() {
        String y;
        ca7 ca7Var = this.F;
        if (ca7Var == null || ca7Var.F0() == null) {
            return;
        }
        ca7 ca7Var2 = this.F;
        long j = ca7Var2.k.date * 1000;
        long j2 = this.O;
        if (j2 == 0) {
            y = am.j0(ca7Var2.F0().size, false, false);
        } else {
            Locale locale = Locale.ENGLISH;
            y = ah4.y(am.j0(j2, false, false), " / ", am.j0(this.F.F0().size, false, false));
        }
        byte b = this.I;
        zm zmVar = this.e;
        if (b == 2) {
            zmVar.setText(new SpannableStringBuilder().append((CharSequence) y).append(' ').append((CharSequence) this.J).append(' ').append(kk4.c(this.F, true, 2, zmVar.getPaint())));
            this.r.setText(jh6.e1(this.F.k.date));
            return;
        }
        zmVar.setText(y + ", " + jh6.a0("formatDateAtTime", null, 2131742260, jh6.D0().B0().format(new Date(j)), jh6.D0().o0().format(new Date(j))));
    }

    public final void f(boolean z) {
        if (z) {
            TransitionSet transitionSet = new TransitionSet();
            ChangeBounds changeBounds = new ChangeBounds();
            changeBounds.setDuration(150L);
            transitionSet.addTransition(new Fade().setDuration(150L)).addTransition(changeBounds);
            transitionSet.setOrdering(0);
            transitionSet.setInterpolator((TimeInterpolator) r63.f);
            TransitionManager.beginDelayedTransition(this, transitionSet);
        }
        ca7 ca7Var = this.F;
        int i = this.y;
        fa6 fa6Var = this.h;
        ca9 ca9Var = this.f;
        zm zmVar = this.e;
        if (ca7Var == null || ca7Var.k.media == null) {
            this.G = false;
            this.H = true;
            fa6Var.setVisibility(4);
            fa6Var.a(false, 0.0f);
            ca9Var.setVisibility(4);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) zmVar.getLayoutParams();
            if (layoutParams != null) {
                layoutParams.leftMargin = am.M(jh6.a0 ? 8.0f : 72.0f);
                layoutParams.rightMargin = am.M(jh6.a0 ? 72.0f : 8.0f);
                zmVar.requestLayout();
            }
            us3.q(i).v(this);
            return;
        }
        this.H = false;
        if (ca7Var.y0 || ca7Var.z0 || !this.w) {
            ca9Var.setVisibility(4);
            fa6Var.setVisibility(4);
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) zmVar.getLayoutParams();
            if (layoutParams2 != null) {
                layoutParams2.leftMargin = am.M(jh6.a0 ? 8.0f : 72.0f);
                layoutParams2.rightMargin = am.M(jh6.a0 ? 72.0f : 8.0f);
                zmVar.requestLayout();
            }
            this.G = false;
            this.H = true;
            us3.q(i).v(this);
            return;
        }
        String s = gf4.s(null, ca7Var.F0());
        us3.q(i).a(s, this.F, this);
        this.G = gf4.H(i).U(s);
        ca9Var.setVisibility(0);
        int i2 = this.G ? 15 : 0;
        z99 z99Var = this.L;
        z99Var.L(i2);
        z99Var.h = true;
        if (z) {
            ca9Var.d();
        } else {
            z99Var.I(this.G ? 15 : 0);
            ca9Var.invalidate();
        }
        FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) zmVar.getLayoutParams();
        if (layoutParams3 != null) {
            layoutParams3.leftMargin = am.M(jh6.a0 ? 8.0f : 86.0f);
            layoutParams3.rightMargin = am.M(jh6.a0 ? 86.0f : 8.0f);
            zmVar.requestLayout();
        }
        if (!this.G) {
            fa6Var.setVisibility(4);
            return;
        }
        fa6Var.setVisibility(0);
        Float s2 = us5.z().s(s);
        if (s2 == null) {
            s2 = Float.valueOf(0.0f);
        }
        fa6Var.a(false, s2.floatValue());
    }

    public lf0 getImageView() {
        return this.b;
    }

    public ca7 getMessage() {
        return this.F;
    }

    @Override // ss3
    public int getObserverTag() {
        return this.E;
    }

    @Override // ss3
    public final void h(long j, long j2) {
        fa6 fa6Var = this.h;
        if (fa6Var.getVisibility() != 0) {
            f(true);
        }
        this.O = j;
        e();
        fa6Var.a(true, Math.min(1.0f, j / j2));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.h.getVisibility() == 0) {
            f(false);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        us3.q(this.y).v(this);
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        mi2 mi2Var = this.n;
        if (mi2Var.a.q) {
            accessibilityNodeInfo.setCheckable(true);
            accessibilityNodeInfo.setChecked(mi2Var.a.q);
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (this.I != 1) {
            TextView textView = this.c;
            int lineCount = textView.getLineCount();
            TextView textView2 = this.s;
            if (lineCount > 1 || (textView2 != null && textView2.getVisibility() == 0)) {
                int measuredHeight = textView.getMeasuredHeight() - am.M(22.0f);
                if (textView2 != null && textView2.getVisibility() == 0) {
                    textView2.layout(textView2.getLeft(), textView2.getTop() + measuredHeight, textView2.getRight(), textView2.getBottom() + measuredHeight);
                    measuredHeight = gp9.w(3.0f, textView2.getMeasuredHeight(), measuredHeight);
                }
                zm zmVar = this.e;
                zmVar.layout(zmVar.getLeft(), zmVar.getTop() + measuredHeight, zmVar.getRight(), zmVar.getBottom() + measuredHeight);
                ca9 ca9Var = this.f;
                ca9Var.layout(ca9Var.getLeft(), ca9Var.getTop() + measuredHeight, ca9Var.getRight(), ca9Var.getBottom() + measuredHeight);
                fa6 fa6Var = this.h;
                fa6Var.layout(fa6Var.getLeft(), (getMeasuredHeight() - fa6Var.getMeasuredHeight()) - (this.x ? 1 : 0), fa6Var.getRight(), getMeasuredHeight() - (this.x ? 1 : 0));
            }
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        TextView textView;
        byte b = this.I;
        if (b == 1) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(am.M(64.0f) + (this.x ? 1 : 0), TLObject.FLAG_30));
            return;
        }
        if (b == 0) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(am.M(56.0f), TLObject.FLAG_30));
            return;
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(am.M(56.0f), TLObject.FLAG_30));
        int measuredHeight = this.c.getMeasuredHeight() + am.M(34.0f) + (this.x ? 1 : 0);
        if (this.K != null && (textView = this.s) != null && this.F.s2()) {
            this.R = true;
            textView.setText(am.R(this.K, (String) this.F.a2.get(0), textView.getMeasuredWidth(), textView.getPaint()));
            this.R = false;
            measuredHeight = gp9.w(3.0f, textView.getMeasuredHeight(), measuredHeight);
        }
        setMeasuredDimension(getMeasuredWidth(), measuredHeight);
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.R) {
            return;
        }
        super.requestLayout();
    }

    public void setDrawDownloadIcon(boolean z) {
        this.w = z;
    }

    public void setEnterAnimationAlpha(float f) {
        if (this.S != f) {
            this.S = f;
            invalidate();
        }
    }

    public void setGlobalGradientView(ao4 ao4Var) {
        this.N = ao4Var;
    }

    public void setPhoto(String str) {
        boolean endsWith = str.endsWith("mp4");
        uc0 uc0Var = this.b;
        if (endsWith) {
            uc0Var.p("vthumb://0:".concat(str), null, null);
            uc0Var.setVisibility(0);
        } else if (!str.endsWith(".jpg") && !str.endsWith(".jpeg") && !str.endsWith(".png") && !str.endsWith(".gif")) {
            uc0Var.setVisibility(8);
        } else {
            uc0Var.p("thumb://0:".concat(str), null, null);
            uc0Var.setVisibility(0);
        }
    }

    public void setPhotoEntry(vt6 vt6Var) {
        String str;
        String str2 = vt6Var.c;
        int i = vt6Var.C;
        uc0 uc0Var = this.b;
        if (str2 != null) {
            uc0Var.p(str2, null, jwb.R4);
            str = vt6Var.c;
        } else if (vt6Var.I != null) {
            if (vt6Var.b) {
                uc0Var.r();
                uc0Var.p("vthumb://" + i + ":" + vt6Var.I, null, jwb.R4);
            } else {
                uc0Var.s(vt6Var.J, vt6Var.K, true);
                uc0Var.p("thumb://" + i + ":" + vt6Var.I, null, jwb.R4);
            }
            str = vt6Var.I;
        } else {
            uc0Var.setImageDrawable(jwb.R4);
            str = "";
        }
        File file = new File(str);
        this.c.setText(file.getName());
        gf4.E(file);
        this.d.setVisibility(8);
        StringBuilder sb = new StringBuilder();
        if (vt6Var.F != 0 && vt6Var.G != 0) {
            if (sb.length() > 0) {
                sb.append(", ");
            }
            Locale locale = Locale.US;
            sb.append(vt6Var.F + "x" + vt6Var.G);
        }
        if (vt6Var.b) {
            if (sb.length() > 0) {
                sb.append(", ");
            }
            sb.append(am.h0(vt6Var.E, false, false));
        }
        if (vt6Var.H != 0) {
            if (sb.length() > 0) {
                sb.append(", ");
            }
            sb.append(am.j0(vt6Var.H, false, false));
        }
        if (sb.length() > 0) {
            sb.append(", ");
        }
        sb.append(jh6.D0().y0().format(vt6Var.D));
        this.e.setText(sb);
        this.a.setVisibility(8);
    }

    @Override // bwb
    public final void updateColors() {
        try {
            this.h.setProgressColor(jwb.w0(jwb.xi, this.M));
            invalidate();
        } catch (Exception e) {
            lf4.g(e, true);
        }
    }

    @Override // bwb
    public final void addColorKeys(HashSet hashSet) {
    }

    @Override // ss3
    public final void m(long j, long j2) {
    }
}
