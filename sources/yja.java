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

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class yja extends FrameLayout implements xsb, qr3 {
    public final int E;
    public z77 F;
    public boolean G;
    public boolean H;
    public final byte I;
    public final SpannableStringBuilder J;
    public CharSequence K;
    public final t69 L;
    public final atb M;
    public rm4 N;
    public long O;
    public boolean P;
    public float Q;
    public boolean R;
    public float S;
    public final ImageView a;
    public final wb0 b;
    public final TextView c;
    public final TextView d;
    public final fm e;
    public final w69 f;
    public final q76 h;
    public final qh2 n;
    public final TextView r;
    public final TextView s;
    public boolean w;
    public boolean x;
    public final int y;

    /* JADX WARN: Multi-variable type inference failed */
    public yja(int i, atb atbVar, Context context) {
        super(context);
        float f;
        this.w = true;
        int i2 = dgc.t0;
        this.y = i2;
        this.S = 1.0f;
        this.M = atbVar;
        this.I = i;
        this.E = sr3.q(i2).k();
        ImageView imageView = new ImageView(context);
        this.a = imageView;
        boolean z = ue6.a0;
        if (i == 1) {
            addView(imageView, vxe.d(42, 42.0f, (z ? 5 : 3) | 48, z ? 0.0f : 15.0f, 12.0f, z ? 15.0f : 0.0f, 0.0f));
        } else {
            addView(imageView, vxe.d(40, 40.0f, (z ? 5 : 3) | 48, z ? 0.0f : 12.0f, 8.0f, z ? 12.0f : 0.0f, 0.0f));
        }
        TextView textView = new TextView(context);
        this.d = textView;
        nf4.x(textView, etb.sj, atbVar, 1, 14.0f);
        textView.setLines(1);
        textView.setMaxLines(1);
        textView.setSingleLine(true);
        textView.setGravity(17);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        textView.setImportantForAccessibility(2);
        boolean z2 = ue6.a0;
        if (i == 1) {
            addView(textView, vxe.d(32, -2.0f, (z2 ? 5 : 3) | 48, z2 ? 0.0f : 20.0f, 28.0f, z2 ? 20.0f : 0.0f, 0.0f));
        } else {
            addView(textView, vxe.d(32, -2.0f, (z2 ? 5 : 3) | 48, z2 ? 0.0f : 16.0f, 22.0f, z2 ? 16.0f : 0.0f, 0.0f));
        }
        wb0 wb0Var = new wb0((byte) 9, context, this);
        this.b = wb0Var;
        wb0Var.setRoundRadius(gl.M(4.0f));
        boolean z3 = ue6.a0;
        if (i == 1) {
            addView(wb0Var, vxe.d(42, 42.0f, (z3 ? 5 : 3) | 48, z3 ? 0.0f : 16.0f, 12.0f, z3 ? 16.0f : 0.0f, 0.0f));
        } else {
            addView(wb0Var, vxe.d(40, 40.0f, (z3 ? 5 : 3) | 48, z3 ? 0.0f : 12.0f, 8.0f, z3 ? 12.0f : 0.0f, 0.0f));
        }
        TextView textView2 = new TextView(context);
        this.c = textView2;
        int i3 = etb.G6;
        nf4.x(textView2, i3, atbVar, 1, 16.0f);
        textView2.setEllipsize(truncateAt);
        textView2.setGravity((ue6.a0 ? 5 : 3) | 16);
        if (i == 1) {
            textView2.setLines(1);
            textView2.setMaxLines(1);
            textView2.setSingleLine(true);
            boolean z4 = ue6.a0;
            addView(textView2, vxe.d(-1, -2.0f, (z4 ? 5 : 3) | 48, z4 ? 8.0f : 72.0f, 9.0f, z4 ? 72.0f : 8.0f, 0.0f));
            f = 14.0f;
        } else if (i == 2) {
            LinearLayout i4 = nm9.i(context, 0);
            boolean z5 = ue6.a0;
            addView(i4, vxe.d(-1, -2.0f, (z5 ? 5 : 3) | 48, z5 ? 16.0f : 72.0f, 5.0f, z5 ? 72.0f : 16.0f, 0.0f));
            TextView textView3 = new TextView(context);
            this.r = textView3;
            cub.X(textView3, etb.A6, atbVar);
            textView3.setTextSize(1, 14.0f);
            f = 14.0f;
            if (ue6.a0) {
                i4.addView(textView3, vxe.l(0.0f, -2, -2));
                i4.addView(textView2, vxe.m(1.0f, -2, -2, 0, 4, 0));
            } else {
                i4.addView(textView2, vxe.l(1.0f, -2, -2));
                i4.addView(textView3, vxe.m(0.0f, -2, -2, 4, 0, 0));
            }
            textView2.setMaxLines(2);
            TextView textView4 = new TextView(context);
            this.s = textView4;
            cub.X(textView4, i3, atbVar);
            textView4.setLines(1);
            textView4.setMaxLines(1);
            textView4.setSingleLine(true);
            textView4.setEllipsize(truncateAt);
            textView4.setGravity((ue6.a0 ? 5 : 3) | 16);
            textView4.setTextSize(1, 13.0f);
            boolean z6 = ue6.a0;
            addView(textView4, vxe.d(-1, -2.0f, (z6 ? 5 : 3) | 48, z6 ? 8.0f : 72.0f, 30.0f, z6 ? 72.0f : 8.0f, 0.0f));
            textView4.setVisibility(8);
        } else {
            f = 14.0f;
            textView2.setMaxLines(1);
            boolean z7 = ue6.a0;
            addView(textView2, vxe.d(-1, -2.0f, (z7 ? 5 : 3) | 48, z7 ? 8.0f : 72.0f, 5.0f, z7 ? 72.0f : 8.0f, 0.0f));
        }
        t69 t69Var = new t69(R.raw.download_arrow, gl.M(f), gl.M(f), true, null);
        this.L = t69Var;
        w69 w69Var = new w69(context);
        this.f = w69Var;
        w69Var.setAnimation(t69Var);
        w69Var.setVisibility(4);
        int i5 = etb.zi;
        cub.s(w69Var, i5, atbVar, PorterDuff.Mode.SRC_IN);
        boolean z8 = ue6.a0;
        if (i == 1) {
            addView(w69Var, vxe.d(14, 14.0f, (z8 ? 5 : 3) | 48, z8 ? 8.0f : 70.0f, 37.0f, z8 ? 72.0f : 8.0f, 0.0f));
        } else {
            addView(w69Var, vxe.d(14, 14.0f, (z8 ? 5 : 3) | 48, z8 ? 8.0f : 70.0f, 33.0f, z8 ? 72.0f : 8.0f, 0.0f));
        }
        fm fmVar = new fm(context);
        this.e = fmVar;
        cub.X(fmVar, etb.A6, atbVar);
        fmVar.setLines(1);
        fmVar.setMaxLines(1);
        fmVar.setSingleLine(true);
        fmVar.setEllipsize(truncateAt);
        fmVar.setGravity((ue6.a0 ? 5 : 3) | 16);
        or7.i(fmVar);
        if (i == 1) {
            fmVar.setTextSize(1, 13.0f);
            boolean z9 = ue6.a0;
            addView(fmVar, vxe.d(-1, -2.0f, (z9 ? 5 : 3) | 48, z9 ? 8.0f : 72.0f, 34.0f, z9 ? 72.0f : 8.0f, 0.0f));
        } else {
            fmVar.setTextSize(1, 13.0f);
            boolean z10 = ue6.a0;
            addView(fmVar, vxe.d(-1, -2.0f, (z10 ? 5 : 3) | 48, z10 ? 8.0f : 72.0f, 30.0f, z10 ? 72.0f : 8.0f, 0.0f));
        }
        q76 q76Var = new q76(context);
        this.h = q76Var;
        q76Var.setProgressColor(etb.v0(i5, atbVar));
        boolean z11 = ue6.a0;
        addView(q76Var, vxe.d(-1, 2.0f, (z11 ? 5 : 3) | 48, z11 ? 0.0f : 72.0f, 54.0f, z11 ? 72.0f : 0.0f, 0.0f));
        qh2 qh2Var = new qh2(21, atbVar, context);
        this.n = qh2Var;
        qh2Var.setVisibility(4);
        qh2Var.b(-1, etb.d6, etb.k7);
        qh2Var.setDrawUnchecked(false);
        qh2Var.setDrawBackgroundAsArc(2);
        boolean z12 = ue6.a0;
        if (i == 1) {
            addView(qh2Var, vxe.d(24, 24.0f, (z12 ? 5 : 3) | 48, z12 ? 0.0f : 38.0f, 36.0f, z12 ? 38.0f : 0.0f, 0.0f));
        } else {
            addView(qh2Var, vxe.d(24, 24.0f, (z12 ? 5 : 3) | 48, z12 ? 0.0f : 33.0f, 28.0f, z12 ? 33.0f : 0.0f, 0.0f));
        }
        if (i == 2) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(".");
            this.J = spannableStringBuilder;
            spannableStringBuilder.setSpan(new uq3(), 0, 1, 0);
        }
    }

    @Override // qr3
    public final void B(boolean z) {
        f(true);
        this.O = 0L;
        e();
    }

    @Override // qr3
    public final void O(String str) {
        this.h.a(true, 1.0f);
        f(true);
        this.O = 0L;
        e();
    }

    public final void a(Canvas canvas) {
        if (this.x) {
            canvas.drawLine(gl.M(72.0f), getHeight() - 1, getWidth() - getPaddingRight(), getHeight() - 1, etb.U0("paintDivider", this.M));
        }
    }

    public final void b(boolean z, boolean z2) {
        qh2 qh2Var = this.n;
        if (qh2Var.getVisibility() != 0) {
            qh2Var.setVisibility(0);
        }
        qh2Var.a(z, z2);
    }

    public final void c(z77 z77Var, boolean z) {
        String str;
        String str2;
        String str3;
        String str4;
        z77 z77Var2 = this.F;
        boolean z2 = (z77Var2 == null || z77Var == null || z77Var2.e1() == z77Var.e1()) ? false : true;
        this.x = z;
        this.F = z77Var;
        this.H = false;
        this.G = false;
        if (!z2) {
            this.O = 0L;
        }
        TLRPC.Document F0 = z77Var.F0();
        TextView textView = this.c;
        TextView textView2 = this.s;
        ImageView imageView = this.a;
        TextView textView3 = this.d;
        wb0 wb0Var = this.b;
        if (F0 != null) {
            if (z77Var.I3()) {
                str = null;
                for (int i = 0; i < F0.attributes.size(); i++) {
                    TLRPC.DocumentAttribute documentAttribute = F0.attributes.get(i);
                    if ((documentAttribute instanceof TLRPC.TL_documentAttributeAudio) && (((str3 = documentAttribute.performer) != null && str3.length() != 0) || ((str4 = documentAttribute.title) != null && str4.length() != 0))) {
                        str = z77Var.w1(true) + " - " + z77Var.y1(true);
                    }
                }
            } else {
                str = null;
            }
            String C = (z77.K4(z77Var.k) || (z77Var.k.media instanceof TLRPC.TL_messageMediaPhoto) || z77.s3(F0, false)) ? null : ud4.C(F0);
            if (TextUtils.isEmpty(C) && (str2 = F0.mime_type) != null) {
                C = str2.startsWith(MediaStreamTrack.VIDEO_TRACK_KIND) ? z77.s3(F0, false) ? ue6.M0(2131753956, null) : ue6.M0(2131753918, null) : F0.mime_type.startsWith("image") ? z77.s3(F0, false) ? ue6.M0(2131753956, null) : ue6.M0(2131753933, null) : F0.mime_type.startsWith(MediaStreamTrack.AUDIO_TRACK_KIND) ? ue6.M0(2131753967, null) : ue6.M0(2131753960, null);
            }
            String str5 = str == null ? C : str;
            ArrayList arrayList = z77Var.a2;
            atb atbVar = this.M;
            CharSequence w1 = gl.w1(str5, arrayList, atbVar);
            if (w1 != null) {
                textView.setText(w1);
            } else {
                textView.setText(str5);
            }
            imageView.setVisibility(0);
            textView3.setVisibility(0);
            imageView.setImageResource(gl.m1(C, false));
            int lastIndexOf = C.lastIndexOf(46);
            textView3.setText(lastIndexOf != -1 ? C.substring(lastIndexOf + 1).toLowerCase() : "");
            TLRPC.PhotoSize x = ud4.x(F0.thumbs, or7.q5, false, null, false);
            TLRPC.PhotoSize x2 = ud4.x(F0.thumbs, 40, false, null, false);
            if (x2 == x) {
                x = null;
            }
            if ((x2 instanceof TLRPC.TL_photoSizeEmpty) || x2 == null) {
                wb0Var.setVisibility(4);
                wb0Var.setImageBitmap(null);
                textView3.setAlpha(1.0f);
                imageView.setAlpha(1.0f);
            } else {
                wb0Var.getImageReceiver().G0 = x == null;
                wb0Var.getImageReceiver().H0 = x == null;
                wb0Var.setVisibility(0);
                if (z77Var.I1 != null) {
                    wb0Var.m(iq5.c(x, F0), "40_40", null, null, z77Var.I1, null, 1, z77Var);
                } else {
                    wb0Var.i(1, 0L, iq5.c(x, F0), iq5.c(x2, F0), z77Var, "40_40", "40_40_b", null);
                }
            }
            e();
            if (z77Var.r2() && !TextUtils.isEmpty(this.F.k.message)) {
                CharSequence w12 = gl.w1(this.F.k.message.replace("\n", " ").replaceAll(" +", " ").trim(), this.F.a2, atbVar);
                this.K = w12;
                if (textView2 != null) {
                    textView2.setVisibility(w12 == null ? 8 : 0);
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
            wb0Var.setVisibility(4);
            wb0Var.setImageBitmap(null);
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
            imageView.setImageResource(gl.m1(str, false));
            imageView.setVisibility(0);
        } else {
            imageView.setVisibility(4);
        }
        byte b = this.I;
        wb0 wb0Var = this.b;
        if (str4 == null) {
            if (i == 0) {
                textView.setAlpha(1.0f);
                imageView.setAlpha(1.0f);
                if (b != 3) {
                    wb0Var.setImageBitmap(null);
                    wb0Var.setVisibility(4);
                }
                setWillNotDraw(!this.x);
            }
            co2 M = etb.M(gl.M(42.0f), i);
            if (i == R.drawable.files_storage) {
                i2 = etb.na;
                i3 = etb.ia;
            } else if (i == R.drawable.files_gallery) {
                i2 = etb.la;
                i3 = etb.ia;
            } else if (i == R.drawable.files_music) {
                i2 = etb.ka;
                i3 = etb.ia;
            } else if (i == R.drawable.files_internal) {
                i2 = etb.ja;
                i3 = etb.ia;
            } else {
                i2 = etb.rj;
                i3 = etb.qj;
            }
            atb atbVar = this.M;
            etb.z1(M, etb.v0(i2, atbVar), false);
            etb.z1(M, etb.v0(i3, atbVar), true);
            wb0Var.setImageDrawable(M);
        } else if (b != 3) {
            wb0Var.p(str4, "42_42", null);
        }
        wb0Var.setVisibility(0);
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
        int measuredWidth = (getMeasuredWidth() - gl.M(12.0f)) - etb.Y0.getIntrinsicWidth();
        int measuredHeight = (getMeasuredHeight() - etb.Y0.getIntrinsicHeight()) >> 1;
        canvas.save();
        float f2 = this.Q;
        canvas.scale(f2, f2, (etb.Y0.getIntrinsicWidth() / 2.0f) + measuredWidth, (etb.Y0.getIntrinsicHeight() / 2.0f) + measuredHeight);
        Drawable drawable = etb.Y0;
        drawable.setBounds(measuredWidth, measuredHeight, drawable.getIntrinsicWidth() + measuredWidth, etb.Y0.getIntrinsicHeight() + measuredHeight);
        etb.Y0.draw(canvas);
        canvas.restore();
    }

    public final void e() {
        String o;
        z77 z77Var = this.F;
        if (z77Var == null || z77Var.F0() == null) {
            return;
        }
        z77 z77Var2 = this.F;
        long j = z77Var2.k.date * 1000;
        long j2 = this.O;
        if (j2 == 0) {
            o = gl.j0(z77Var2.F0().size, false, false);
        } else {
            Locale locale = Locale.ENGLISH;
            o = rw6.o(gl.j0(j2, false, false), " / ", gl.j0(this.F.F0().size, false, false));
        }
        byte b = this.I;
        fm fmVar = this.e;
        if (b == 2) {
            fmVar.setText(new SpannableStringBuilder().append((CharSequence) o).append(' ').append((CharSequence) this.J).append(' ').append(zi4.c(this.F, true, 2, fmVar.getPaint())));
            this.r.setText(ue6.e1(this.F.k.date));
            return;
        }
        fmVar.setText(o + ", " + ue6.a0("formatDateAtTime", null, 2131742331, ue6.D0().B0().format(new Date(j)), ue6.D0().o0().format(new Date(j))));
    }

    public final void f(boolean z) {
        if (z) {
            TransitionSet transitionSet = new TransitionSet();
            ChangeBounds changeBounds = new ChangeBounds();
            changeBounds.setDuration(150L);
            transitionSet.addTransition(new Fade().setDuration(150L)).addTransition(changeBounds);
            transitionSet.setOrdering(0);
            transitionSet.setInterpolator((TimeInterpolator) q53.f);
            TransitionManager.beginDelayedTransition(this, transitionSet);
        }
        z77 z77Var = this.F;
        int i = this.y;
        q76 q76Var = this.h;
        w69 w69Var = this.f;
        fm fmVar = this.e;
        if (z77Var == null || z77Var.k.media == null) {
            this.G = false;
            this.H = true;
            q76Var.setVisibility(4);
            q76Var.a(false, 0.0f);
            w69Var.setVisibility(4);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) fmVar.getLayoutParams();
            if (layoutParams != null) {
                layoutParams.leftMargin = gl.M(ue6.a0 ? 8.0f : 72.0f);
                layoutParams.rightMargin = gl.M(ue6.a0 ? 72.0f : 8.0f);
                fmVar.requestLayout();
            }
            sr3.q(i).v(this);
            return;
        }
        this.H = false;
        if (z77Var.y0 || z77Var.z0 || !this.w) {
            w69Var.setVisibility(4);
            q76Var.setVisibility(4);
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) fmVar.getLayoutParams();
            if (layoutParams2 != null) {
                layoutParams2.leftMargin = gl.M(ue6.a0 ? 8.0f : 72.0f);
                layoutParams2.rightMargin = gl.M(ue6.a0 ? 72.0f : 8.0f);
                fmVar.requestLayout();
            }
            this.G = false;
            this.H = true;
            sr3.q(i).v(this);
            return;
        }
        String s = ud4.s(null, z77Var.F0());
        sr3.q(i).a(s, this.F, this);
        this.G = ud4.H(i).U(s);
        w69Var.setVisibility(0);
        int i2 = this.G ? 15 : 0;
        t69 t69Var = this.L;
        t69Var.K(i2);
        t69Var.h = true;
        if (z) {
            w69Var.d();
        } else {
            t69Var.H(this.G ? 15 : 0);
            w69Var.invalidate();
        }
        FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) fmVar.getLayoutParams();
        if (layoutParams3 != null) {
            layoutParams3.leftMargin = gl.M(ue6.a0 ? 8.0f : 86.0f);
            layoutParams3.rightMargin = gl.M(ue6.a0 ? 86.0f : 8.0f);
            fmVar.requestLayout();
        }
        if (!this.G) {
            q76Var.setVisibility(4);
            return;
        }
        q76Var.setVisibility(0);
        Float s2 = hq5.z().s(s);
        if (s2 == null) {
            s2 = Float.valueOf(0.0f);
        }
        q76Var.a(false, s2.floatValue());
    }

    public ne0 getImageView() {
        return this.b;
    }

    public z77 getMessage() {
        return this.F;
    }

    @Override // qr3
    public int getObserverTag() {
        return this.E;
    }

    @Override // qr3
    public final void h(long j, long j2) {
        q76 q76Var = this.h;
        if (q76Var.getVisibility() != 0) {
            f(true);
        }
        this.O = j;
        e();
        q76Var.a(true, Math.min(1.0f, j / j2));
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
        sr3.q(this.y).v(this);
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        qh2 qh2Var = this.n;
        if (qh2Var.a.q) {
            accessibilityNodeInfo.setCheckable(true);
            accessibilityNodeInfo.setChecked(qh2Var.a.q);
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
                int measuredHeight = textView.getMeasuredHeight() - gl.M(22.0f);
                if (textView2 != null && textView2.getVisibility() == 0) {
                    textView2.layout(textView2.getLeft(), textView2.getTop() + measuredHeight, textView2.getRight(), textView2.getBottom() + measuredHeight);
                    measuredHeight = nm9.v(3.0f, textView2.getMeasuredHeight(), measuredHeight);
                }
                fm fmVar = this.e;
                fmVar.layout(fmVar.getLeft(), fmVar.getTop() + measuredHeight, fmVar.getRight(), fmVar.getBottom() + measuredHeight);
                w69 w69Var = this.f;
                w69Var.layout(w69Var.getLeft(), w69Var.getTop() + measuredHeight, w69Var.getRight(), w69Var.getBottom() + measuredHeight);
                q76 q76Var = this.h;
                q76Var.layout(q76Var.getLeft(), (getMeasuredHeight() - q76Var.getMeasuredHeight()) - (this.x ? 1 : 0), q76Var.getRight(), getMeasuredHeight() - (this.x ? 1 : 0));
            }
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        TextView textView;
        byte b = this.I;
        if (b == 1) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(gl.M(64.0f) + (this.x ? 1 : 0), TLObject.FLAG_30));
            return;
        }
        if (b == 0) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(gl.M(56.0f), TLObject.FLAG_30));
            return;
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(gl.M(56.0f), TLObject.FLAG_30));
        int measuredHeight = this.c.getMeasuredHeight() + gl.M(34.0f) + (this.x ? 1 : 0);
        if (this.K != null && (textView = this.s) != null && this.F.r2()) {
            this.R = true;
            textView.setText(gl.R(this.K, (String) this.F.a2.get(0), textView.getMeasuredWidth(), textView.getPaint()));
            this.R = false;
            measuredHeight = nm9.v(3.0f, textView.getMeasuredHeight(), measuredHeight);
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

    public void setGlobalGradientView(rm4 rm4Var) {
        this.N = rm4Var;
    }

    public void setPhoto(String str) {
        boolean endsWith = str.endsWith("mp4");
        wb0 wb0Var = this.b;
        if (endsWith) {
            wb0Var.p("vthumb://0:".concat(str), null, null);
            wb0Var.setVisibility(0);
        } else if (!str.endsWith(".jpg") && !str.endsWith(".jpeg") && !str.endsWith(".png") && !str.endsWith(".gif")) {
            wb0Var.setVisibility(8);
        } else {
            wb0Var.p("thumb://0:".concat(str), null, null);
            wb0Var.setVisibility(0);
        }
    }

    public void setPhotoEntry(rr6 rr6Var) {
        String str;
        String str2 = rr6Var.c;
        int i = rr6Var.C;
        wb0 wb0Var = this.b;
        if (str2 != null) {
            wb0Var.p(str2, null, etb.R4);
            str = rr6Var.c;
        } else if (rr6Var.I != null) {
            if (rr6Var.b) {
                wb0Var.r();
                wb0Var.p("vthumb://" + i + ":" + rr6Var.I, null, etb.R4);
            } else {
                wb0Var.s(rr6Var.J, rr6Var.K, true);
                wb0Var.p("thumb://" + i + ":" + rr6Var.I, null, etb.R4);
            }
            str = rr6Var.I;
        } else {
            wb0Var.setImageDrawable(etb.R4);
            str = "";
        }
        File file = new File(str);
        this.c.setText(file.getName());
        ud4.E(file);
        this.d.setVisibility(8);
        StringBuilder sb = new StringBuilder();
        if (rr6Var.F != 0 && rr6Var.G != 0) {
            if (sb.length() > 0) {
                sb.append(", ");
            }
            Locale locale = Locale.US;
            sb.append(rr6Var.F + "x" + rr6Var.G);
        }
        if (rr6Var.b) {
            if (sb.length() > 0) {
                sb.append(", ");
            }
            sb.append(gl.h0(rr6Var.E, false, false));
        }
        if (rr6Var.H != 0) {
            if (sb.length() > 0) {
                sb.append(", ");
            }
            sb.append(gl.j0(rr6Var.H, false, false));
        }
        if (sb.length() > 0) {
            sb.append(", ");
        }
        sb.append(ue6.D0().y0().format(rr6Var.D));
        this.e.setText(sb);
        this.a.setVisibility(8);
    }

    @Override // xsb
    public final void updateColors() {
        try {
            this.h.setProgressColor(etb.v0(etb.zi, this.M));
            invalidate();
        } catch (Exception e) {
            zd4.g(e, true);
        }
    }

    @Override // xsb
    public final void addColorKeys(HashSet hashSet) {
    }

    @Override // qr3
    public final void l(long j, long j2) {
    }
}
