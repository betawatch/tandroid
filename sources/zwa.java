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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class zwa extends FrameLayout implements w6c, ex3 {
    public final int H;
    public qh7 I;
    public boolean J;
    public boolean K;
    public final byte L;
    public final SpannableStringBuilder M;
    public CharSequence N;
    public final vi9 O;
    public final z6c P;
    public nt4 Q;
    public long R;
    public boolean S;
    public float T;
    public boolean U;
    public float V;
    public final ImageView a;
    public final ge0 b;
    public final TextView c;
    public final TextView d;
    public final bo e;
    public final yi9 f;
    public final rh6 h;
    public final dl2 n;
    public final TextView r;
    public final TextView s;
    public boolean w;
    public boolean x;
    public final int y;

    /* JADX WARN: Multi-variable type inference failed */
    public zwa(int i, z6c z6cVar, Context context) {
        super(context);
        float f;
        this.w = true;
        int i2 = yuc.w0;
        this.y = i2;
        this.V = 1.0f;
        this.P = z6cVar;
        this.L = i;
        this.H = gx3.q(i2).k();
        ImageView imageView = new ImageView(context);
        this.a = imageView;
        boolean z = uo6.a0;
        if (i == 1) {
            addView(imageView, eff.d(42, 42.0f, (z ? 5 : 3) | 48, z ? 0.0f : 15.0f, 12.0f, z ? 15.0f : 0.0f, 0.0f));
        } else {
            addView(imageView, eff.d(40, 40.0f, (z ? 5 : 3) | 48, z ? 0.0f : 12.0f, 8.0f, z ? 12.0f : 0.0f, 0.0f));
        }
        TextView textView = new TextView(context);
        this.d = textView;
        pl4.w(textView, d7c.kj, z6cVar, 1, 14.0f);
        textView.setLines(1);
        textView.setMaxLines(1);
        textView.setSingleLine(true);
        textView.setGravity(17);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        textView.setImportantForAccessibility(2);
        boolean z2 = uo6.a0;
        if (i == 1) {
            addView(textView, eff.d(32, -2.0f, (z2 ? 5 : 3) | 48, z2 ? 0.0f : 20.0f, 28.0f, z2 ? 20.0f : 0.0f, 0.0f));
        } else {
            addView(textView, eff.d(32, -2.0f, (z2 ? 5 : 3) | 48, z2 ? 0.0f : 16.0f, 22.0f, z2 ? 16.0f : 0.0f, 0.0f));
        }
        ge0 ge0Var = new ge0((byte) 9, context, this);
        this.b = ge0Var;
        ge0Var.setRoundRadius(cn.M(4.0f));
        boolean z3 = uo6.a0;
        if (i == 1) {
            addView(ge0Var, eff.d(42, 42.0f, (z3 ? 5 : 3) | 48, z3 ? 0.0f : 16.0f, 12.0f, z3 ? 16.0f : 0.0f, 0.0f));
        } else {
            addView(ge0Var, eff.d(40, 40.0f, (z3 ? 5 : 3) | 48, z3 ? 0.0f : 12.0f, 8.0f, z3 ? 12.0f : 0.0f, 0.0f));
        }
        TextView textView2 = new TextView(context);
        this.c = textView2;
        int i3 = d7c.A6;
        pl4.w(textView2, i3, z6cVar, 1, 16.0f);
        textView2.setEllipsize(truncateAt);
        textView2.setGravity((uo6.a0 ? 5 : 3) | 16);
        if (i == 1) {
            textView2.setLines(1);
            textView2.setMaxLines(1);
            textView2.setSingleLine(true);
            boolean z4 = uo6.a0;
            addView(textView2, eff.d(-1, -2.0f, (z4 ? 5 : 3) | 48, z4 ? 8.0f : 72.0f, 9.0f, z4 ? 72.0f : 8.0f, 0.0f));
            f = 14.0f;
        } else if (i == 2) {
            LinearLayout j = hd9.j(context, 0);
            boolean z5 = uo6.a0;
            addView(j, eff.d(-1, -2.0f, (z5 ? 5 : 3) | 48, z5 ? 16.0f : 72.0f, 5.0f, z5 ? 72.0f : 16.0f, 0.0f));
            TextView textView3 = new TextView(context);
            this.r = textView3;
            f8c.X(textView3, d7c.u6, z6cVar);
            textView3.setTextSize(1, 14.0f);
            f = 14.0f;
            if (uo6.a0) {
                j.addView(textView3, eff.l(0.0f, -2, -2));
                j.addView(textView2, eff.m(1.0f, -2, -2, 0, 4, 0));
            } else {
                j.addView(textView2, eff.l(1.0f, -2, -2));
                j.addView(textView3, eff.m(0.0f, -2, -2, 4, 0, 0));
            }
            textView2.setMaxLines(2);
            TextView textView4 = new TextView(context);
            this.s = textView4;
            f8c.X(textView4, i3, z6cVar);
            textView4.setLines(1);
            textView4.setMaxLines(1);
            textView4.setSingleLine(true);
            textView4.setEllipsize(truncateAt);
            textView4.setGravity((uo6.a0 ? 5 : 3) | 16);
            textView4.setTextSize(1, 13.0f);
            boolean z6 = uo6.a0;
            addView(textView4, eff.d(-1, -2.0f, (z6 ? 5 : 3) | 48, z6 ? 8.0f : 72.0f, 30.0f, z6 ? 72.0f : 8.0f, 0.0f));
            textView4.setVisibility(8);
        } else {
            f = 14.0f;
            textView2.setMaxLines(1);
            boolean z7 = uo6.a0;
            addView(textView2, eff.d(-1, -2.0f, (z7 ? 5 : 3) | 48, z7 ? 8.0f : 72.0f, 5.0f, z7 ? 72.0f : 8.0f, 0.0f));
        }
        vi9 vi9Var = new vi9(R.raw.download_arrow, cn.M(f), cn.M(f), true, null);
        this.O = vi9Var;
        yi9 yi9Var = new yi9(context);
        this.f = yi9Var;
        yi9Var.setAnimation(vi9Var);
        yi9Var.setVisibility(4);
        int i4 = d7c.ri;
        f8c.s(yi9Var, i4, z6cVar, PorterDuff.Mode.SRC_IN);
        boolean z8 = uo6.a0;
        if (i == 1) {
            addView(yi9Var, eff.d(14, 14.0f, (z8 ? 5 : 3) | 48, z8 ? 8.0f : 70.0f, 37.0f, z8 ? 72.0f : 8.0f, 0.0f));
        } else {
            addView(yi9Var, eff.d(14, 14.0f, (z8 ? 5 : 3) | 48, z8 ? 8.0f : 70.0f, 33.0f, z8 ? 72.0f : 8.0f, 0.0f));
        }
        bo boVar = new bo(context);
        this.e = boVar;
        f8c.X(boVar, d7c.u6, z6cVar);
        boVar.setLines(1);
        boVar.setMaxLines(1);
        boVar.setSingleLine(true);
        boVar.setEllipsize(truncateAt);
        boVar.setGravity((uo6.a0 ? 5 : 3) | 16);
        v28.i(boVar);
        if (i == 1) {
            boVar.setTextSize(1, 13.0f);
            boolean z9 = uo6.a0;
            addView(boVar, eff.d(-1, -2.0f, (z9 ? 5 : 3) | 48, z9 ? 8.0f : 72.0f, 34.0f, z9 ? 72.0f : 8.0f, 0.0f));
        } else {
            boVar.setTextSize(1, 13.0f);
            boolean z10 = uo6.a0;
            addView(boVar, eff.d(-1, -2.0f, (z10 ? 5 : 3) | 48, z10 ? 8.0f : 72.0f, 30.0f, z10 ? 72.0f : 8.0f, 0.0f));
        }
        rh6 rh6Var = new rh6(context);
        this.h = rh6Var;
        rh6Var.setProgressColor(d7c.u0(i4, z6cVar));
        boolean z11 = uo6.a0;
        addView(rh6Var, eff.d(-1, 2.0f, (z11 ? 5 : 3) | 48, z11 ? 0.0f : 72.0f, 54.0f, z11 ? 72.0f : 0.0f, 0.0f));
        dl2 dl2Var = new dl2(21, z6cVar, context);
        this.n = dl2Var;
        dl2Var.setVisibility(4);
        dl2Var.b(-1, d7c.X5, d7c.e7);
        dl2Var.setDrawUnchecked(false);
        dl2Var.setDrawBackgroundAsArc(2);
        boolean z12 = uo6.a0;
        if (i == 1) {
            addView(dl2Var, eff.d(24, 24.0f, (z12 ? 5 : 3) | 48, z12 ? 0.0f : 38.0f, 36.0f, z12 ? 38.0f : 0.0f, 0.0f));
        } else {
            addView(dl2Var, eff.d(24, 24.0f, (z12 ? 5 : 3) | 48, z12 ? 0.0f : 33.0f, 28.0f, z12 ? 33.0f : 0.0f, 0.0f));
        }
        if (i == 2) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(".");
            this.M = spannableStringBuilder;
            spannableStringBuilder.setSpan(new iw3(), 0, 1, 0);
        }
    }

    @Override // ex3
    public final void G(boolean z) {
        f(true);
        this.R = 0L;
        e();
    }

    @Override // ex3
    public final void S(String str) {
        this.h.a(true, 1.0f);
        f(true);
        this.R = 0L;
        e();
    }

    public final void a(Canvas canvas) {
        if (this.x) {
            canvas.drawLine(cn.M(72.0f), getHeight() - 1, getWidth() - getPaddingRight(), getHeight() - 1, d7c.V0(this.P));
        }
    }

    public final void b(boolean z, boolean z2) {
        dl2 dl2Var = this.n;
        if (dl2Var.getVisibility() != 0) {
            dl2Var.setVisibility(0);
        }
        dl2Var.a(z, z2);
    }

    public final void c(qh7 qh7Var, boolean z) {
        String str;
        String str2;
        String str3;
        String str4;
        qh7 qh7Var2 = this.I;
        boolean z2 = (qh7Var2 == null || qh7Var == null || qh7Var2.i1() == qh7Var.i1()) ? false : true;
        this.x = z;
        this.I = qh7Var;
        this.K = false;
        this.J = false;
        if (!z2) {
            this.R = 0L;
        }
        TLRPC.Document I0 = qh7Var.I0();
        TextView textView = this.c;
        TextView textView2 = this.s;
        ImageView imageView = this.a;
        TextView textView3 = this.d;
        ge0 ge0Var = this.b;
        if (I0 != null) {
            if (qh7Var.U3()) {
                str = null;
                for (int i = 0; i < I0.attributes.size(); i++) {
                    TLRPC.DocumentAttribute documentAttribute = I0.attributes.get(i);
                    if ((documentAttribute instanceof TLRPC.TL_documentAttributeAudio) && (((str3 = documentAttribute.performer) != null && str3.length() != 0) || ((str4 = documentAttribute.title) != null && str4.length() != 0))) {
                        str = qh7Var.A1(true) + " - " + qh7Var.C1(true);
                    }
                }
            } else {
                str = null;
            }
            String D = (qh7.X4(qh7Var.k) || (qh7Var.k.media instanceof TLRPC.TL_messageMediaPhoto) || qh7.E3(I0, false)) ? null : mk4.D(I0);
            if (TextUtils.isEmpty(D) && (str2 = I0.mime_type) != null) {
                D = str2.startsWith(MediaStreamTrack.VIDEO_TRACK_KIND) ? qh7.E3(I0, false) ? uo6.M0(2131753924, null) : uo6.M0(2131753886, null) : I0.mime_type.startsWith("image") ? qh7.E3(I0, false) ? uo6.M0(2131753924, null) : uo6.M0(2131753901, null) : I0.mime_type.startsWith(MediaStreamTrack.AUDIO_TRACK_KIND) ? uo6.M0(2131753935, null) : uo6.M0(2131753928, null);
            }
            String str5 = str == null ? D : str;
            ArrayList arrayList = qh7Var.b2;
            z6c z6cVar = this.P;
            CharSequence z1 = cn.z1(str5, arrayList, z6cVar);
            if (z1 != null) {
                textView.setText(z1);
            } else {
                textView.setText(str5);
            }
            imageView.setVisibility(0);
            textView3.setVisibility(0);
            imageView.setImageResource(cn.p1(D, false));
            int lastIndexOf = D.lastIndexOf(46);
            textView3.setText(lastIndexOf != -1 ? D.substring(lastIndexOf + 1).toLowerCase() : "");
            TLRPC.PhotoSize y = mk4.y(I0.thumbs, v28.q5, false, null, false);
            TLRPC.PhotoSize y2 = mk4.y(I0.thumbs, 40, false, null, false);
            if (y2 == y) {
                y = null;
            }
            if ((y2 instanceof TLRPC.TL_photoSizeEmpty) || y2 == null) {
                ge0Var.setVisibility(4);
                ge0Var.setImageBitmap(null);
                textView3.setAlpha(1.0f);
                imageView.setAlpha(1.0f);
            } else {
                ge0Var.getImageReceiver().J0 = y == null;
                ge0Var.getImageReceiver().K0 = y == null;
                ge0Var.setVisibility(0);
                if (qh7Var.I1 != null) {
                    ge0Var.l(tz5.c(y, I0), "40_40", null, null, qh7Var.I1, null, 1, qh7Var);
                } else {
                    ge0Var.h(1, 0L, tz5.c(y, I0), tz5.c(y2, I0), qh7Var, "40_40", "40_40_b", null);
                }
            }
            e();
            if (qh7Var.A2() && !TextUtils.isEmpty(this.I.k.message)) {
                CharSequence z12 = cn.z1(this.I.k.message.replace("\n", " ").replaceAll(" +", " ").trim(), this.I.b2, z6cVar);
                this.N = z12;
                if (textView2 != null) {
                    textView2.setVisibility(z12 == null ? 8 : 0);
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
            ge0Var.setVisibility(4);
            ge0Var.setImageBitmap(null);
            this.N = null;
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
            imageView.setImageResource(cn.p1(str, false));
            imageView.setVisibility(0);
        } else {
            imageView.setVisibility(4);
        }
        byte b = this.L;
        ge0 ge0Var = this.b;
        if (str4 == null) {
            if (i == 0) {
                textView.setAlpha(1.0f);
                imageView.setAlpha(1.0f);
                if (b != 3) {
                    ge0Var.setImageBitmap(null);
                    ge0Var.setVisibility(4);
                }
                setWillNotDraw(!this.x);
            }
            qr2 K = d7c.K(cn.M(42.0f), i);
            if (i == R.drawable.files_storage) {
                i2 = d7c.ha;
                i3 = d7c.ca;
            } else if (i == R.drawable.files_gallery) {
                i2 = d7c.fa;
                i3 = d7c.ca;
            } else if (i == R.drawable.files_music) {
                i2 = d7c.ea;
                i3 = d7c.ca;
            } else if (i == R.drawable.files_internal) {
                i2 = d7c.da;
                i3 = d7c.ca;
            } else {
                i2 = d7c.jj;
                i3 = d7c.ij;
            }
            z6c z6cVar = this.P;
            d7c.A1(K, d7c.u0(i2, z6cVar), false);
            d7c.A1(K, d7c.u0(i3, z6cVar), true);
            ge0Var.setImageDrawable(K);
        } else if (b != 3) {
            ge0Var.p(str4, "42_42", null);
        }
        ge0Var.setVisibility(0);
        setWillNotDraw(!this.x);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        if (this.V == 1.0f || this.Q == null) {
            super.dispatchDraw(canvas);
            a(canvas);
        } else {
            canvas.saveLayerAlpha(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), (int) ((1.0f - this.V) * 255.0f), 31);
            this.Q.setViewType(3);
            this.Q.updateColors();
            this.Q.f();
            this.Q.draw(canvas);
            canvas.restore();
            canvas.saveLayerAlpha(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), (int) (this.V * 255.0f), 31);
            super.dispatchDraw(canvas);
            a(canvas);
            canvas.restore();
        }
        boolean z = this.S;
        float f = this.T;
        if (z) {
            if (f != 1.0f) {
                this.T = f + 0.10666667f;
                invalidate();
            }
        } else {
            if (f == 0.0f) {
                return;
            }
            if (f != 0.0f) {
                this.T = f - 0.10666667f;
                invalidate();
            }
        }
        this.T = Utilities.i(this.T, 1.0f, 0.0f);
        int measuredWidth = (getMeasuredWidth() - cn.M(12.0f)) - d7c.W0.getIntrinsicWidth();
        int measuredHeight = (getMeasuredHeight() - d7c.W0.getIntrinsicHeight()) >> 1;
        canvas.save();
        float f2 = this.T;
        canvas.scale(f2, f2, (d7c.W0.getIntrinsicWidth() / 2.0f) + measuredWidth, (d7c.W0.getIntrinsicHeight() / 2.0f) + measuredHeight);
        Drawable drawable = d7c.W0;
        drawable.setBounds(measuredWidth, measuredHeight, drawable.getIntrinsicWidth() + measuredWidth, d7c.W0.getIntrinsicHeight() + measuredHeight);
        d7c.W0.draw(canvas);
        canvas.restore();
    }

    public final void e() {
        String n;
        qh7 qh7Var = this.I;
        if (qh7Var == null || qh7Var.I0() == null) {
            return;
        }
        qh7 qh7Var2 = this.I;
        long j = qh7Var2.k.date * 1000;
        long j2 = this.R;
        if (j2 == 0) {
            n = cn.j0(qh7Var2.I0().size, false, false);
        } else {
            Locale locale = Locale.ENGLISH;
            n = jz6.n(cn.j0(j2, false, false), " / ", cn.j0(this.I.I0().size, false, false));
        }
        byte b = this.L;
        bo boVar = this.e;
        if (b == 2) {
            boVar.setText(new SpannableStringBuilder().append((CharSequence) n).append(' ').append((CharSequence) this.M).append(' ').append(vp4.c(this.I, true, 2, boVar.getPaint())));
            this.r.setText(uo6.e1(this.I.k.date));
            return;
        }
        boVar.setText(n + ", " + uo6.a0("formatDateAtTime", null, 2131742129, uo6.D0().B0().format(new Date(j)), uo6.D0().o0().format(new Date(j))));
    }

    public final void f(boolean z) {
        if (z) {
            TransitionSet transitionSet = new TransitionSet();
            ChangeBounds changeBounds = new ChangeBounds();
            changeBounds.setDuration(150L);
            transitionSet.addTransition(new Fade().setDuration(150L)).addTransition(changeBounds);
            transitionSet.setOrdering(0);
            transitionSet.setInterpolator((TimeInterpolator) k93.f);
            TransitionManager.beginDelayedTransition(this, transitionSet);
        }
        qh7 qh7Var = this.I;
        int i = this.y;
        rh6 rh6Var = this.h;
        yi9 yi9Var = this.f;
        bo boVar = this.e;
        if (qh7Var == null || qh7Var.k.media == null) {
            this.J = false;
            this.K = true;
            rh6Var.setVisibility(4);
            rh6Var.a(false, 0.0f);
            yi9Var.setVisibility(4);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) boVar.getLayoutParams();
            if (layoutParams != null) {
                layoutParams.leftMargin = cn.M(uo6.a0 ? 8.0f : 72.0f);
                layoutParams.rightMargin = cn.M(uo6.a0 ? 72.0f : 8.0f);
                boVar.requestLayout();
            }
            gx3.q(i).v(this);
            return;
        }
        this.K = false;
        if (qh7Var.y0 || qh7Var.z0 || !this.w) {
            yi9Var.setVisibility(4);
            rh6Var.setVisibility(4);
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) boVar.getLayoutParams();
            if (layoutParams2 != null) {
                layoutParams2.leftMargin = cn.M(uo6.a0 ? 8.0f : 72.0f);
                layoutParams2.rightMargin = cn.M(uo6.a0 ? 72.0f : 8.0f);
                boVar.requestLayout();
            }
            this.J = false;
            this.K = true;
            gx3.q(i).v(this);
            return;
        }
        String t = mk4.t(null, qh7Var.I0());
        gx3.q(i).a(t, this.I, this);
        this.J = mk4.I(i).V(t);
        yi9Var.setVisibility(0);
        int i2 = this.J ? 15 : 0;
        vi9 vi9Var = this.O;
        vi9Var.L(i2);
        vi9Var.h = true;
        if (z) {
            yi9Var.d();
        } else {
            vi9Var.I(this.J ? 15 : 0);
            yi9Var.invalidate();
        }
        FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) boVar.getLayoutParams();
        if (layoutParams3 != null) {
            layoutParams3.leftMargin = cn.M(uo6.a0 ? 8.0f : 86.0f);
            layoutParams3.rightMargin = cn.M(uo6.a0 ? 86.0f : 8.0f);
            boVar.requestLayout();
        }
        if (!this.J) {
            rh6Var.setVisibility(4);
            return;
        }
        rh6Var.setVisibility(0);
        Float s = sz5.z().s(t);
        if (s == null) {
            s = Float.valueOf(0.0f);
        }
        rh6Var.a(false, s.floatValue());
    }

    public yg0 getImageView() {
        return this.b;
    }

    public qh7 getMessage() {
        return this.I;
    }

    @Override // ex3
    public int getObserverTag() {
        return this.H;
    }

    @Override // ex3
    public final void i(long j, long j2) {
        rh6 rh6Var = this.h;
        if (rh6Var.getVisibility() != 0) {
            f(true);
        }
        this.R = j;
        e();
        rh6Var.a(true, Math.min(1.0f, j / j2));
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
        gx3.q(this.y).v(this);
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        dl2 dl2Var = this.n;
        if (dl2Var.a.q) {
            accessibilityNodeInfo.setCheckable(true);
            accessibilityNodeInfo.setChecked(dl2Var.a.q);
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (this.L != 1) {
            TextView textView = this.c;
            int lineCount = textView.getLineCount();
            TextView textView2 = this.s;
            if (lineCount > 1 || (textView2 != null && textView2.getVisibility() == 0)) {
                int measuredHeight = textView.getMeasuredHeight() - cn.M(22.0f);
                if (textView2 != null && textView2.getVisibility() == 0) {
                    textView2.layout(textView2.getLeft(), textView2.getTop() + measuredHeight, textView2.getRight(), textView2.getBottom() + measuredHeight);
                    measuredHeight = hd9.v(3.0f, textView2.getMeasuredHeight(), measuredHeight);
                }
                bo boVar = this.e;
                boVar.layout(boVar.getLeft(), boVar.getTop() + measuredHeight, boVar.getRight(), boVar.getBottom() + measuredHeight);
                yi9 yi9Var = this.f;
                yi9Var.layout(yi9Var.getLeft(), yi9Var.getTop() + measuredHeight, yi9Var.getRight(), yi9Var.getBottom() + measuredHeight);
                rh6 rh6Var = this.h;
                rh6Var.layout(rh6Var.getLeft(), (getMeasuredHeight() - rh6Var.getMeasuredHeight()) - (this.x ? 1 : 0), rh6Var.getRight(), getMeasuredHeight() - (this.x ? 1 : 0));
            }
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        TextView textView;
        byte b = this.L;
        if (b == 1) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(cn.M(64.0f) + (this.x ? 1 : 0), TLObject.FLAG_30));
            return;
        }
        if (b == 0) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(cn.M(56.0f), TLObject.FLAG_30));
            return;
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(cn.M(56.0f), TLObject.FLAG_30));
        int measuredHeight = this.c.getMeasuredHeight() + cn.M(34.0f) + (this.x ? 1 : 0);
        if (this.N != null && (textView = this.s) != null && this.I.A2()) {
            this.U = true;
            textView.setText(cn.R(this.N, (String) this.I.b2.get(0), textView.getMeasuredWidth(), textView.getPaint()));
            this.U = false;
            measuredHeight = hd9.v(3.0f, textView.getMeasuredHeight(), measuredHeight);
        }
        setMeasuredDimension(getMeasuredWidth(), measuredHeight);
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.U) {
            return;
        }
        super.requestLayout();
    }

    public void setDrawDownloadIcon(boolean z) {
        this.w = z;
    }

    public void setEnterAnimationAlpha(float f) {
        if (this.V != f) {
            this.V = f;
            invalidate();
        }
    }

    public void setGlobalGradientView(nt4 nt4Var) {
        this.Q = nt4Var;
    }

    public void setPhoto(String str) {
        boolean endsWith = str.endsWith("mp4");
        ge0 ge0Var = this.b;
        if (endsWith) {
            ge0Var.p("vthumb://0:".concat(str), null, null);
            ge0Var.setVisibility(0);
        } else if (!str.endsWith(".jpg") && !str.endsWith(".jpeg") && !str.endsWith(".png") && !str.endsWith(".gif")) {
            ge0Var.setVisibility(8);
        } else {
            ge0Var.p("thumb://0:".concat(str), null, null);
            ge0Var.setVisibility(0);
        }
    }

    public void setPhotoEntry(l17 l17Var) {
        String str;
        String str2 = l17Var.c;
        int i = l17Var.C;
        ge0 ge0Var = this.b;
        if (str2 != null) {
            ge0Var.p(str2, null, d7c.L4);
            str = l17Var.c;
        } else if (l17Var.I != null) {
            if (l17Var.b) {
                ge0Var.r();
                ge0Var.p("vthumb://" + i + ":" + l17Var.I, null, d7c.L4);
            } else {
                ge0Var.s(l17Var.J, l17Var.K, true);
                ge0Var.p("thumb://" + i + ":" + l17Var.I, null, d7c.L4);
            }
            str = l17Var.I;
        } else {
            ge0Var.setImageDrawable(d7c.L4);
            str = "";
        }
        File file = new File(str);
        this.c.setText(file.getName());
        mk4.F(file);
        this.d.setVisibility(8);
        StringBuilder sb = new StringBuilder();
        if (l17Var.F != 0 && l17Var.G != 0) {
            if (sb.length() > 0) {
                sb.append(", ");
            }
            Locale locale = Locale.US;
            sb.append(l17Var.F + "x" + l17Var.G);
        }
        if (l17Var.b) {
            if (sb.length() > 0) {
                sb.append(", ");
            }
            sb.append(cn.h0(l17Var.E, false, false));
        }
        if (l17Var.H != 0) {
            if (sb.length() > 0) {
                sb.append(", ");
            }
            sb.append(cn.j0(l17Var.H, false, false));
        }
        if (sb.length() > 0) {
            sb.append(", ");
        }
        sb.append(uo6.D0().y0().format(l17Var.D));
        this.e.setText(sb);
        this.a.setVisibility(8);
    }

    @Override // w6c
    public final void updateColors() {
        try {
            this.h.setProgressColor(d7c.u0(d7c.ri, this.P));
            invalidate();
        } catch (Exception e) {
            rk4.g(e, true);
        }
    }

    @Override // w6c
    public final void addColorKeys(HashSet hashSet) {
    }

    @Override // ex3
    public final void n(long j, long j2) {
    }
}
