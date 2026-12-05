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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class vla extends FrameLayout implements evb, ms3 {
    public final int E;
    public e97 F;
    public boolean G;
    public boolean H;
    public final byte I;
    public final SpannableStringBuilder J;
    public CharSequence K;
    public final u89 L;
    public final hvb M;
    public vn4 N;
    public long O;
    public boolean P;
    public float Q;
    public boolean R;
    public float S;
    public final ImageView a;
    public final kc0 b;
    public final TextView c;
    public final TextView d;
    public final om e;
    public final x89 f;
    public final w86 h;
    public final di2 n;
    public final TextView r;
    public final TextView s;
    public boolean w;
    public boolean x;
    public final int y;

    /* JADX WARN: Multi-variable type inference failed */
    public vla(int i, hvb hvbVar, Context context) {
        super(context);
        float f;
        this.w = true;
        int i2 = nic.t0;
        this.y = i2;
        this.S = 1.0f;
        this.M = hvbVar;
        this.I = i;
        this.E = os3.q(i2).k();
        ImageView imageView = new ImageView(context);
        this.a = imageView;
        boolean z = ag6.a0;
        if (i == 1) {
            addView(imageView, j0f.d(42, 42.0f, (z ? 5 : 3) | 48, z ? 0.0f : 15.0f, 12.0f, z ? 15.0f : 0.0f, 0.0f));
        } else {
            addView(imageView, j0f.d(40, 40.0f, (z ? 5 : 3) | 48, z ? 0.0f : 12.0f, 8.0f, z ? 12.0f : 0.0f, 0.0f));
        }
        TextView textView = new TextView(context);
        this.d = textView;
        tg4.x(textView, lvb.sj, hvbVar, 1, 14.0f);
        textView.setLines(1);
        textView.setMaxLines(1);
        textView.setSingleLine(true);
        textView.setGravity(17);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        textView.setImportantForAccessibility(2);
        boolean z2 = ag6.a0;
        if (i == 1) {
            addView(textView, j0f.d(32, -2.0f, (z2 ? 5 : 3) | 48, z2 ? 0.0f : 20.0f, 28.0f, z2 ? 20.0f : 0.0f, 0.0f));
        } else {
            addView(textView, j0f.d(32, -2.0f, (z2 ? 5 : 3) | 48, z2 ? 0.0f : 16.0f, 22.0f, z2 ? 16.0f : 0.0f, 0.0f));
        }
        kc0 kc0Var = new kc0((byte) 9, context, this);
        this.b = kc0Var;
        kc0Var.setRoundRadius(pl.M(4.0f));
        boolean z3 = ag6.a0;
        if (i == 1) {
            addView(kc0Var, j0f.d(42, 42.0f, (z3 ? 5 : 3) | 48, z3 ? 0.0f : 16.0f, 12.0f, z3 ? 16.0f : 0.0f, 0.0f));
        } else {
            addView(kc0Var, j0f.d(40, 40.0f, (z3 ? 5 : 3) | 48, z3 ? 0.0f : 12.0f, 8.0f, z3 ? 12.0f : 0.0f, 0.0f));
        }
        TextView textView2 = new TextView(context);
        this.c = textView2;
        int i3 = lvb.G6;
        tg4.x(textView2, i3, hvbVar, 1, 16.0f);
        textView2.setEllipsize(truncateAt);
        textView2.setGravity((ag6.a0 ? 5 : 3) | 16);
        if (i == 1) {
            textView2.setLines(1);
            textView2.setMaxLines(1);
            textView2.setSingleLine(true);
            boolean z4 = ag6.a0;
            addView(textView2, j0f.d(-1, -2.0f, (z4 ? 5 : 3) | 48, z4 ? 8.0f : 72.0f, 9.0f, z4 ? 72.0f : 8.0f, 0.0f));
            f = 14.0f;
        } else if (i == 2) {
            LinearLayout i4 = io9.i(context, 0);
            boolean z5 = ag6.a0;
            addView(i4, j0f.d(-1, -2.0f, (z5 ? 5 : 3) | 48, z5 ? 16.0f : 72.0f, 5.0f, z5 ? 72.0f : 16.0f, 0.0f));
            TextView textView3 = new TextView(context);
            this.r = textView3;
            jwb.X(textView3, lvb.A6, hvbVar);
            textView3.setTextSize(1, 14.0f);
            f = 14.0f;
            if (ag6.a0) {
                i4.addView(textView3, j0f.l(0.0f, -2, -2));
                i4.addView(textView2, j0f.m(1.0f, -2, -2, 0, 4, 0));
            } else {
                i4.addView(textView2, j0f.l(1.0f, -2, -2));
                i4.addView(textView3, j0f.m(0.0f, -2, -2, 4, 0, 0));
            }
            textView2.setMaxLines(2);
            TextView textView4 = new TextView(context);
            this.s = textView4;
            jwb.X(textView4, i3, hvbVar);
            textView4.setLines(1);
            textView4.setMaxLines(1);
            textView4.setSingleLine(true);
            textView4.setEllipsize(truncateAt);
            textView4.setGravity((ag6.a0 ? 5 : 3) | 16);
            textView4.setTextSize(1, 13.0f);
            boolean z6 = ag6.a0;
            addView(textView4, j0f.d(-1, -2.0f, (z6 ? 5 : 3) | 48, z6 ? 8.0f : 72.0f, 30.0f, z6 ? 72.0f : 8.0f, 0.0f));
            textView4.setVisibility(8);
        } else {
            f = 14.0f;
            textView2.setMaxLines(1);
            boolean z7 = ag6.a0;
            addView(textView2, j0f.d(-1, -2.0f, (z7 ? 5 : 3) | 48, z7 ? 8.0f : 72.0f, 5.0f, z7 ? 72.0f : 8.0f, 0.0f));
        }
        u89 u89Var = new u89(R.raw.download_arrow, pl.M(f), pl.M(f), true, null);
        this.L = u89Var;
        x89 x89Var = new x89(context);
        this.f = x89Var;
        x89Var.setAnimation(u89Var);
        x89Var.setVisibility(4);
        int i5 = lvb.zi;
        jwb.s(x89Var, i5, hvbVar, PorterDuff.Mode.SRC_IN);
        boolean z8 = ag6.a0;
        if (i == 1) {
            addView(x89Var, j0f.d(14, 14.0f, (z8 ? 5 : 3) | 48, z8 ? 8.0f : 70.0f, 37.0f, z8 ? 72.0f : 8.0f, 0.0f));
        } else {
            addView(x89Var, j0f.d(14, 14.0f, (z8 ? 5 : 3) | 48, z8 ? 8.0f : 70.0f, 33.0f, z8 ? 72.0f : 8.0f, 0.0f));
        }
        om omVar = new om(context);
        this.e = omVar;
        jwb.X(omVar, lvb.A6, hvbVar);
        omVar.setLines(1);
        omVar.setMaxLines(1);
        omVar.setSingleLine(true);
        omVar.setEllipsize(truncateAt);
        omVar.setGravity((ag6.a0 ? 5 : 3) | 16);
        rt7.i(omVar);
        if (i == 1) {
            omVar.setTextSize(1, 13.0f);
            boolean z9 = ag6.a0;
            addView(omVar, j0f.d(-1, -2.0f, (z9 ? 5 : 3) | 48, z9 ? 8.0f : 72.0f, 34.0f, z9 ? 72.0f : 8.0f, 0.0f));
        } else {
            omVar.setTextSize(1, 13.0f);
            boolean z10 = ag6.a0;
            addView(omVar, j0f.d(-1, -2.0f, (z10 ? 5 : 3) | 48, z10 ? 8.0f : 72.0f, 30.0f, z10 ? 72.0f : 8.0f, 0.0f));
        }
        w86 w86Var = new w86(context);
        this.h = w86Var;
        w86Var.setProgressColor(lvb.v0(i5, hvbVar));
        boolean z11 = ag6.a0;
        addView(w86Var, j0f.d(-1, 2.0f, (z11 ? 5 : 3) | 48, z11 ? 0.0f : 72.0f, 54.0f, z11 ? 72.0f : 0.0f, 0.0f));
        di2 di2Var = new di2(21, hvbVar, context);
        this.n = di2Var;
        di2Var.setVisibility(4);
        di2Var.b(-1, lvb.d6, lvb.k7);
        di2Var.setDrawUnchecked(false);
        di2Var.setDrawBackgroundAsArc(2);
        boolean z12 = ag6.a0;
        if (i == 1) {
            addView(di2Var, j0f.d(24, 24.0f, (z12 ? 5 : 3) | 48, z12 ? 0.0f : 38.0f, 36.0f, z12 ? 38.0f : 0.0f, 0.0f));
        } else {
            addView(di2Var, j0f.d(24, 24.0f, (z12 ? 5 : 3) | 48, z12 ? 0.0f : 33.0f, 28.0f, z12 ? 33.0f : 0.0f, 0.0f));
        }
        if (i == 2) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(".");
            this.J = spannableStringBuilder;
            spannableStringBuilder.setSpan(new qr3(), 0, 1, 0);
        }
    }

    @Override // ms3
    public final void C(boolean z) {
        f(true);
        this.O = 0L;
        e();
    }

    @Override // ms3
    public final void O(String str) {
        this.h.a(true, 1.0f);
        f(true);
        this.O = 0L;
        e();
    }

    public final void a(Canvas canvas) {
        if (this.x) {
            canvas.drawLine(pl.M(72.0f), getHeight() - 1, getWidth() - getPaddingRight(), getHeight() - 1, lvb.U0("paintDivider", this.M));
        }
    }

    public final void b(boolean z, boolean z2) {
        di2 di2Var = this.n;
        if (di2Var.getVisibility() != 0) {
            di2Var.setVisibility(0);
        }
        di2Var.a(z, z2);
    }

    public final void c(e97 e97Var, boolean z) {
        String str;
        String str2;
        String str3;
        String str4;
        e97 e97Var2 = this.F;
        boolean z2 = (e97Var2 == null || e97Var == null || e97Var2.f1() == e97Var.f1()) ? false : true;
        this.x = z;
        this.F = e97Var;
        this.H = false;
        this.G = false;
        if (!z2) {
            this.O = 0L;
        }
        TLRPC.Document F0 = e97Var.F0();
        TextView textView = this.c;
        TextView textView2 = this.s;
        ImageView imageView = this.a;
        TextView textView3 = this.d;
        kc0 kc0Var = this.b;
        if (F0 != null) {
            if (e97Var.J3()) {
                str = null;
                for (int i = 0; i < F0.attributes.size(); i++) {
                    TLRPC.DocumentAttribute documentAttribute = F0.attributes.get(i);
                    if ((documentAttribute instanceof TLRPC.TL_documentAttributeAudio) && (((str3 = documentAttribute.performer) != null && str3.length() != 0) || ((str4 = documentAttribute.title) != null && str4.length() != 0))) {
                        str = e97Var.x1(true) + " - " + e97Var.z1(true);
                    }
                }
            } else {
                str = null;
            }
            String C = (e97.L4(e97Var.k) || (e97Var.k.media instanceof TLRPC.TL_messageMediaPhoto) || e97.t3(F0, false)) ? null : ze4.C(F0);
            if (TextUtils.isEmpty(C) && (str2 = F0.mime_type) != null) {
                C = str2.startsWith(MediaStreamTrack.VIDEO_TRACK_KIND) ? e97.t3(F0, false) ? ag6.M0(2131753956, null) : ag6.M0(2131753918, null) : F0.mime_type.startsWith("image") ? e97.t3(F0, false) ? ag6.M0(2131753956, null) : ag6.M0(2131753933, null) : F0.mime_type.startsWith(MediaStreamTrack.AUDIO_TRACK_KIND) ? ag6.M0(2131753967, null) : ag6.M0(2131753960, null);
            }
            String str5 = str == null ? C : str;
            ArrayList arrayList = e97Var.a2;
            hvb hvbVar = this.M;
            CharSequence x1 = pl.x1(str5, arrayList, hvbVar);
            if (x1 != null) {
                textView.setText(x1);
            } else {
                textView.setText(str5);
            }
            imageView.setVisibility(0);
            textView3.setVisibility(0);
            imageView.setImageResource(pl.n1(C, false));
            int lastIndexOf = C.lastIndexOf(46);
            textView3.setText(lastIndexOf != -1 ? C.substring(lastIndexOf + 1).toLowerCase() : "");
            TLRPC.PhotoSize x = ze4.x(F0.thumbs, rt7.q5, false, null, false);
            TLRPC.PhotoSize x2 = ze4.x(F0.thumbs, 40, false, null, false);
            if (x2 == x) {
                x = null;
            }
            if ((x2 instanceof TLRPC.TL_photoSizeEmpty) || x2 == null) {
                kc0Var.setVisibility(4);
                kc0Var.setImageBitmap(null);
                textView3.setAlpha(1.0f);
                imageView.setAlpha(1.0f);
            } else {
                kc0Var.getImageReceiver().G0 = x == null;
                kc0Var.getImageReceiver().H0 = x == null;
                kc0Var.setVisibility(0);
                if (e97Var.I1 != null) {
                    kc0Var.l(lr5.c(x, F0), "40_40", null, null, e97Var.I1, null, 1, e97Var);
                } else {
                    kc0Var.h(1, 0L, lr5.c(x, F0), lr5.c(x2, F0), e97Var, "40_40", "40_40_b", null);
                }
            }
            e();
            if (e97Var.s2() && !TextUtils.isEmpty(this.F.k.message)) {
                CharSequence x12 = pl.x1(this.F.k.message.replace("\n", " ").replaceAll(" +", " ").trim(), this.F.a2, hvbVar);
                this.K = x12;
                if (textView2 != null) {
                    textView2.setVisibility(x12 == null ? 8 : 0);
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
            kc0Var.setVisibility(4);
            kc0Var.setImageBitmap(null);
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
            imageView.setImageResource(pl.n1(str, false));
            imageView.setVisibility(0);
        } else {
            imageView.setVisibility(4);
        }
        byte b = this.I;
        kc0 kc0Var = this.b;
        if (str4 == null) {
            if (i == 0) {
                textView.setAlpha(1.0f);
                imageView.setAlpha(1.0f);
                if (b != 3) {
                    kc0Var.setImageBitmap(null);
                    kc0Var.setVisibility(4);
                }
                setWillNotDraw(!this.x);
            }
            qo2 M = lvb.M(pl.M(42.0f), i);
            if (i == R.drawable.files_storage) {
                i2 = lvb.na;
                i3 = lvb.ia;
            } else if (i == R.drawable.files_gallery) {
                i2 = lvb.la;
                i3 = lvb.ia;
            } else if (i == R.drawable.files_music) {
                i2 = lvb.ka;
                i3 = lvb.ia;
            } else if (i == R.drawable.files_internal) {
                i2 = lvb.ja;
                i3 = lvb.ia;
            } else {
                i2 = lvb.rj;
                i3 = lvb.qj;
            }
            hvb hvbVar = this.M;
            lvb.z1(M, lvb.v0(i2, hvbVar), false);
            lvb.z1(M, lvb.v0(i3, hvbVar), true);
            kc0Var.setImageDrawable(M);
        } else if (b != 3) {
            kc0Var.p(str4, "42_42", null);
        }
        kc0Var.setVisibility(0);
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
        int measuredWidth = (getMeasuredWidth() - pl.M(12.0f)) - lvb.Y0.getIntrinsicWidth();
        int measuredHeight = (getMeasuredHeight() - lvb.Y0.getIntrinsicHeight()) >> 1;
        canvas.save();
        float f2 = this.Q;
        canvas.scale(f2, f2, (lvb.Y0.getIntrinsicWidth() / 2.0f) + measuredWidth, (lvb.Y0.getIntrinsicHeight() / 2.0f) + measuredHeight);
        Drawable drawable = lvb.Y0;
        drawable.setBounds(measuredWidth, measuredHeight, drawable.getIntrinsicWidth() + measuredWidth, lvb.Y0.getIntrinsicHeight() + measuredHeight);
        lvb.Y0.draw(canvas);
        canvas.restore();
    }

    public final void e() {
        String o;
        e97 e97Var = this.F;
        if (e97Var == null || e97Var.F0() == null) {
            return;
        }
        e97 e97Var2 = this.F;
        long j = e97Var2.k.date * 1000;
        long j2 = this.O;
        if (j2 == 0) {
            o = pl.j0(e97Var2.F0().size, false, false);
        } else {
            Locale locale = Locale.ENGLISH;
            o = wx6.o(pl.j0(j2, false, false), " / ", pl.j0(this.F.F0().size, false, false));
        }
        byte b = this.I;
        om omVar = this.e;
        if (b == 2) {
            omVar.setText(new SpannableStringBuilder().append((CharSequence) o).append(' ').append((CharSequence) this.J).append(' ').append(ek4.c(this.F, true, 2, omVar.getPaint())));
            this.r.setText(ag6.e1(this.F.k.date));
            return;
        }
        omVar.setText(o + ", " + ag6.a0("formatDateAtTime", null, 2131742282, ag6.D0().B0().format(new Date(j)), ag6.D0().o0().format(new Date(j))));
    }

    public final void f(boolean z) {
        if (z) {
            TransitionSet transitionSet = new TransitionSet();
            ChangeBounds changeBounds = new ChangeBounds();
            changeBounds.setDuration(150L);
            transitionSet.addTransition(new Fade().setDuration(150L)).addTransition(changeBounds);
            transitionSet.setOrdering(0);
            transitionSet.setInterpolator((TimeInterpolator) j63.f);
            TransitionManager.beginDelayedTransition(this, transitionSet);
        }
        e97 e97Var = this.F;
        int i = this.y;
        w86 w86Var = this.h;
        x89 x89Var = this.f;
        om omVar = this.e;
        if (e97Var == null || e97Var.k.media == null) {
            this.G = false;
            this.H = true;
            w86Var.setVisibility(4);
            w86Var.a(false, 0.0f);
            x89Var.setVisibility(4);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) omVar.getLayoutParams();
            if (layoutParams != null) {
                layoutParams.leftMargin = pl.M(ag6.a0 ? 8.0f : 72.0f);
                layoutParams.rightMargin = pl.M(ag6.a0 ? 72.0f : 8.0f);
                omVar.requestLayout();
            }
            os3.q(i).v(this);
            return;
        }
        this.H = false;
        if (e97Var.y0 || e97Var.z0 || !this.w) {
            x89Var.setVisibility(4);
            w86Var.setVisibility(4);
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) omVar.getLayoutParams();
            if (layoutParams2 != null) {
                layoutParams2.leftMargin = pl.M(ag6.a0 ? 8.0f : 72.0f);
                layoutParams2.rightMargin = pl.M(ag6.a0 ? 72.0f : 8.0f);
                omVar.requestLayout();
            }
            this.G = false;
            this.H = true;
            os3.q(i).v(this);
            return;
        }
        String s = ze4.s(null, e97Var.F0());
        os3.q(i).a(s, this.F, this);
        this.G = ze4.H(i).U(s);
        x89Var.setVisibility(0);
        int i2 = this.G ? 15 : 0;
        u89 u89Var = this.L;
        u89Var.L(i2);
        u89Var.h = true;
        if (z) {
            x89Var.d();
        } else {
            u89Var.I(this.G ? 15 : 0);
            x89Var.invalidate();
        }
        FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) omVar.getLayoutParams();
        if (layoutParams3 != null) {
            layoutParams3.leftMargin = pl.M(ag6.a0 ? 8.0f : 86.0f);
            layoutParams3.rightMargin = pl.M(ag6.a0 ? 86.0f : 8.0f);
            omVar.requestLayout();
        }
        if (!this.G) {
            w86Var.setVisibility(4);
            return;
        }
        w86Var.setVisibility(0);
        Float s2 = kr5.z().s(s);
        if (s2 == null) {
            s2 = Float.valueOf(0.0f);
        }
        w86Var.a(false, s2.floatValue());
    }

    public bf0 getImageView() {
        return this.b;
    }

    public e97 getMessage() {
        return this.F;
    }

    @Override // ms3
    public int getObserverTag() {
        return this.E;
    }

    @Override // ms3
    public final void i(long j, long j2) {
        w86 w86Var = this.h;
        if (w86Var.getVisibility() != 0) {
            f(true);
        }
        this.O = j;
        e();
        w86Var.a(true, Math.min(1.0f, j / j2));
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
        os3.q(this.y).v(this);
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        di2 di2Var = this.n;
        if (di2Var.a.q) {
            accessibilityNodeInfo.setCheckable(true);
            accessibilityNodeInfo.setChecked(di2Var.a.q);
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
                int measuredHeight = textView.getMeasuredHeight() - pl.M(22.0f);
                if (textView2 != null && textView2.getVisibility() == 0) {
                    textView2.layout(textView2.getLeft(), textView2.getTop() + measuredHeight, textView2.getRight(), textView2.getBottom() + measuredHeight);
                    measuredHeight = io9.v(3.0f, textView2.getMeasuredHeight(), measuredHeight);
                }
                om omVar = this.e;
                omVar.layout(omVar.getLeft(), omVar.getTop() + measuredHeight, omVar.getRight(), omVar.getBottom() + measuredHeight);
                x89 x89Var = this.f;
                x89Var.layout(x89Var.getLeft(), x89Var.getTop() + measuredHeight, x89Var.getRight(), x89Var.getBottom() + measuredHeight);
                w86 w86Var = this.h;
                w86Var.layout(w86Var.getLeft(), (getMeasuredHeight() - w86Var.getMeasuredHeight()) - (this.x ? 1 : 0), w86Var.getRight(), getMeasuredHeight() - (this.x ? 1 : 0));
            }
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        TextView textView;
        byte b = this.I;
        if (b == 1) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(pl.M(64.0f) + (this.x ? 1 : 0), TLObject.FLAG_30));
            return;
        }
        if (b == 0) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(pl.M(56.0f), TLObject.FLAG_30));
            return;
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(pl.M(56.0f), TLObject.FLAG_30));
        int measuredHeight = this.c.getMeasuredHeight() + pl.M(34.0f) + (this.x ? 1 : 0);
        if (this.K != null && (textView = this.s) != null && this.F.s2()) {
            this.R = true;
            textView.setText(pl.R(this.K, (String) this.F.a2.get(0), textView.getMeasuredWidth(), textView.getPaint()));
            this.R = false;
            measuredHeight = io9.v(3.0f, textView.getMeasuredHeight(), measuredHeight);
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

    public void setGlobalGradientView(vn4 vn4Var) {
        this.N = vn4Var;
    }

    public void setPhoto(String str) {
        boolean endsWith = str.endsWith("mp4");
        kc0 kc0Var = this.b;
        if (endsWith) {
            kc0Var.p("vthumb://0:".concat(str), null, null);
            kc0Var.setVisibility(0);
        } else if (!str.endsWith(".jpg") && !str.endsWith(".jpeg") && !str.endsWith(".png") && !str.endsWith(".gif")) {
            kc0Var.setVisibility(8);
        } else {
            kc0Var.p("thumb://0:".concat(str), null, null);
            kc0Var.setVisibility(0);
        }
    }

    public void setPhotoEntry(ws6 ws6Var) {
        String str;
        String str2 = ws6Var.c;
        int i = ws6Var.C;
        kc0 kc0Var = this.b;
        if (str2 != null) {
            kc0Var.p(str2, null, lvb.R4);
            str = ws6Var.c;
        } else if (ws6Var.I != null) {
            if (ws6Var.b) {
                kc0Var.r();
                kc0Var.p("vthumb://" + i + ":" + ws6Var.I, null, lvb.R4);
            } else {
                kc0Var.s(ws6Var.J, ws6Var.K, true);
                kc0Var.p("thumb://" + i + ":" + ws6Var.I, null, lvb.R4);
            }
            str = ws6Var.I;
        } else {
            kc0Var.setImageDrawable(lvb.R4);
            str = "";
        }
        File file = new File(str);
        this.c.setText(file.getName());
        ze4.E(file);
        this.d.setVisibility(8);
        StringBuilder sb = new StringBuilder();
        if (ws6Var.F != 0 && ws6Var.G != 0) {
            if (sb.length() > 0) {
                sb.append(", ");
            }
            Locale locale = Locale.US;
            sb.append(ws6Var.F + "x" + ws6Var.G);
        }
        if (ws6Var.b) {
            if (sb.length() > 0) {
                sb.append(", ");
            }
            sb.append(pl.h0(ws6Var.E, false, false));
        }
        if (ws6Var.H != 0) {
            if (sb.length() > 0) {
                sb.append(", ");
            }
            sb.append(pl.j0(ws6Var.H, false, false));
        }
        if (sb.length() > 0) {
            sb.append(", ");
        }
        sb.append(ag6.D0().y0().format(ws6Var.D));
        this.e.setText(sb);
        this.a.setVisibility(8);
    }

    @Override // evb
    public final void updateColors() {
        try {
            this.h.setProgressColor(lvb.v0(lvb.zi, this.M));
            invalidate();
        } catch (Exception e) {
            ef4.g(e, true);
        }
    }

    @Override // evb
    public final void addColorKeys(HashSet hashSet) {
    }

    @Override // ms3
    public final void m(long j, long j2) {
    }
}
