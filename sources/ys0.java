// default package

import android.R;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.RectF;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.text.Layout;
import android.text.Spannable;
import android.text.SpannableStringBuilder;
import android.text.StaticLayout;
import android.text.TextUtils;
import android.text.style.ClickableSpan;
import android.text.style.URLSpan;
import android.view.MotionEvent;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import j$.util.Objects;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_bots;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public abstract class ys0 extends View {
    public int H;
    public final ImageReceiver I;
    public boolean J;
    public boolean K;
    public final int L;
    public boolean M;
    public final e4a N;
    public int O;
    public Paint P;
    public Paint Q;
    public StaticLayout a;
    public String b;
    public String c;
    public String d;
    public int e;
    public int f;
    public int h;
    public int n;
    public qj6 r;
    public final mj6 s;
    public ws0 w;
    public final int x;
    public final krd y;

    public ys0(int i, krd krdVar, Context context) {
        super(context);
        this.s = new mj6(this);
        this.L = an.M(4.0f);
        this.x = i;
        this.y = krdVar;
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.I = imageReceiver;
        imageReceiver.N0 = true;
        imageReceiver.E0 = true;
        imageReceiver.v1 = (short) 300;
        int u0 = ord.u0(ord.c6, krdVar);
        int i2 = pxa.U0;
        this.O = i2;
        e4a W = ord.W(u0, i2, i2);
        this.N = W;
        W.setCallback(this);
    }

    public final void a() {
        if (this.r != null) {
            this.r = null;
        }
        this.s.e(true);
        invalidate();
    }

    /* JADX WARN: Can't wrap try/catch for region: R(17:18|(1:128)(1:25)|(1:127)(1:28)|29|(1:126)(1:32)|33|(2:35|(3:37|(1:39)|40))(1:(2:99|(15:101|(1:103)(2:109|(16:111|(4:113|(3:115|(2:117|118)(1:120)|119)|121|122)(1:125)|123|124|105|(1:107)|108|42|43|44|(1:46)(1:95)|47|48|(9:50|(1:52)(7:76|(1:78)|79|(4:82|(2:84|85)(1:87)|86|80)|88|89|(1:91))|53|54|55|(1:57)(1:73)|58|(2:59|(1:61)(1:62))|(1:71))(2:92|(1:94))|66|(2:68|69)(1:70)))|104|105|(0)|108|42|43|44|(0)(0)|47|48|(0)(0)|66|(0)(0))))|41|42|43|44|(0)(0)|47|48|(0)(0)|66|(0)(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:97:0x0180, code lost:
    
        r0 = r9;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:107:0x016f  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0192  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x01ab  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0292  */
    /* JADX WARN: Removed duplicated region for block: B:70:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:92:0x027f  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x019a  */
    /* JADX WARN: Type inference failed for: r27v3 */
    /* JADX WARN: Type inference failed for: r27v4 */
    /* JADX WARN: Type inference failed for: r27v5 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(boolean z, long j, String str, TLObject tLObject, TL_bots.BotInfo botInfo, String str2) {
        float f;
        BitmapDrawable bitmapDrawable;
        float f2;
        boolean z2;
        boolean z3;
        int min;
        boolean z4;
        int i;
        boolean z5 = tLObject != null;
        boolean isEmpty = TextUtils.isEmpty(str);
        if ((str == null || str.length() == 0) && TextUtils.isEmpty(str2) && !z5) {
            setVisibility(8);
            return;
        }
        String str3 = str == null ? "" : str;
        if (str3.equals(this.b) && TextUtils.equals(this.c, str2) && this.J == z5) {
            return;
        }
        boolean z6 = TextUtils.isEmpty(str3) && tLObject == null && !TextUtils.isEmpty(str2) && j != 0;
        boolean z7 = z5 || z6;
        this.J = z7;
        this.K = !isEmpty || z6;
        float f3 = 4.0f;
        ImageReceiver imageReceiver = this.I;
        if (z6) {
            if (!Objects.equals(this.d, "setup")) {
                this.d = "setup";
                imageReceiver.f0(new rn2(new xs0(getContext())));
                int M = an.M(pxa.U0) - an.M(2.0f);
                int M2 = an.M(4.0f);
                if (!this.K) {
                    M2 = M;
                }
                imageReceiver.q0(M, M, M2, M2);
            }
        } else if (z7) {
            String o = jl4.o(botInfo);
            if (!Objects.equals(this.d, o)) {
                this.d = o;
                if (tLObject instanceof TLRPC.TL_photo) {
                    TLRPC.Photo photo = (TLRPC.Photo) tLObject;
                    imageReceiver.c0(oz5.i(hk4.y(photo.sizes, 400, false, null, false), photo), "400_400", null, "jpg", botInfo, 0);
                } else if (tLObject instanceof TLRPC.Document) {
                    TLRPC.Document document = (TLRPC.Document) tLObject;
                    TLRPC.PhotoSize y = hk4.y(document.thumbs, 400, false, null, false);
                    if (pxa.o() != 0) {
                        ArrayList<TLRPC.PhotoSize> arrayList = document.thumbs;
                        int size = arrayList.size();
                        f = 2.0f;
                        BitmapDrawable bitmapDrawable2 = null;
                        int i2 = 0;
                        while (i2 < size) {
                            TLRPC.PhotoSize photoSize = arrayList.get(i2);
                            i2++;
                            float f4 = f3;
                            TLRPC.PhotoSize photoSize2 = photoSize;
                            if (photoSize2 instanceof TLRPC.TL_photoStrippedSize) {
                                bitmapDrawable2 = new BitmapDrawable(getResources(), nz5.B("b", photoSize2.bytes));
                            }
                            f3 = f4;
                        }
                        bitmapDrawable = bitmapDrawable2;
                    } else {
                        f = 2.0f;
                        bitmapDrawable = null;
                    }
                    f2 = f3;
                    z2 = true;
                    imageReceiver.X(oz5.b(document), "g", oz5.d(vh7.N0(document), document), null, oz5.c(y, document), "86_86_b", bitmapDrawable, document.size, "mp4", botInfo, 0);
                    int M3 = an.M(pxa.U0) - an.M(f);
                    int M4 = an.M(f2);
                    if (!this.K) {
                        M4 = M3;
                    }
                    imageReceiver.q0(M3, M3, M4, M4);
                    z3 = z2;
                    String str4 = an.U.matcher(str3).replaceAll("\u200c");
                    this.b = str4;
                    this.c = str2;
                    setVisibility(0);
                    if (an.S1()) {
                        min = an.S0();
                    } else {
                        Point point = an.q;
                        min = Math.min(point.x, point.y);
                    }
                    int i3 = (int) (min * 0.7f);
                    if (this.K) {
                        String[] split = str3.split("\n");
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                        if (z6) {
                            Object[] objArr = new Object[2];
                            objArr[0] = dm3.k(this.x, j);
                            objArr[z3] = str2;
                            qz6.u(null, null, 2131748330, objArr, spannableStringBuilder);
                            z4 = false;
                        } else {
                            String M0 = qo6.M0(2131753015, null);
                            if (z) {
                                spannableStringBuilder.append((CharSequence) M0);
                                spannableStringBuilder.append((CharSequence) "\n\n");
                            }
                            for (int i4 = 0; i4 < split.length; i4++) {
                                spannableStringBuilder.append((CharSequence) split[i4].trim());
                                if (i4 != split.length - 1) {
                                    spannableStringBuilder.append((CharSequence) "\n");
                                }
                            }
                            z4 = false;
                            vh7.d(spannableStringBuilder, false);
                            if (z) {
                                spannableStringBuilder.setSpan(new ice(an.o()), 0, M0.length(), 33);
                            }
                        }
                        p24.l(spannableStringBuilder, ord.i2.getFontMetricsInt(), z4);
                        try {
                            StaticLayout staticLayout = new StaticLayout(spannableStringBuilder, ord.i2, i3 - (this.J ? an.M(5.0f) : 0), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                            this.a = staticLayout;
                            int i5 = 0;
                            this.e = 0;
                            this.f = staticLayout.getHeight() + an.M(22.0f);
                            int lineCount = this.a.getLineCount();
                            while (true) {
                                i = this.e;
                                if (i5 >= lineCount) {
                                    break;
                                }
                                this.e = (int) Math.ceil(Math.max(i, this.a.getLineWidth(i5) + this.a.getLineLeft(i5)));
                                i5++;
                            }
                            if (i > i3 || this.J) {
                                this.e = i3;
                            }
                        } catch (Exception e) {
                            mk4.g(e, z3);
                        }
                    } else if (this.J) {
                        this.e = i3;
                    }
                    int M5 = an.M(22.0f) + this.e;
                    this.e = M5;
                    if (this.J) {
                        int i6 = this.f;
                        int i7 = (int) (M5 * 0.5625d);
                        this.H = i7;
                        this.f = de9.v(f2, i7, i6);
                        return;
                    }
                    return;
                }
                f = 2.0f;
                f2 = 4.0f;
                z2 = true;
                int M32 = an.M(pxa.U0) - an.M(f);
                int M42 = an.M(f2);
                if (!this.K) {
                }
                imageReceiver.q0(M32, M32, M42, M42);
                z3 = z2;
                String str42 = an.U.matcher(str3).replaceAll("\u200c");
                this.b = str42;
                this.c = str2;
                setVisibility(0);
                if (an.S1()) {
                }
                int i32 = (int) (min * 0.7f);
                if (this.K) {
                }
                int M52 = an.M(22.0f) + this.e;
                this.e = M52;
                if (this.J) {
                }
            }
        }
        f2 = 4.0f;
        z3 = 1;
        String str422 = an.U.matcher(str3).replaceAll("\u200c");
        this.b = str422;
        this.c = str2;
        setVisibility(0);
        if (an.S1()) {
        }
        int i322 = (int) (min * 0.7f);
        if (this.K) {
        }
        int M522 = an.M(22.0f) + this.e;
        this.e = M522;
        if (this.J) {
        }
    }

    public int getSideMenuWidth() {
        return 0;
    }

    public CharSequence getText() {
        StaticLayout staticLayout = this.a;
        if (staticLayout == null) {
            return null;
        }
        return staticLayout.getText();
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.I.H();
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.I.J();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        canvas.save();
        canvas.translate(getSideMenuWidth() / 2.0f, 0.0f);
        int width = (getWidth() - this.e) / 2;
        int M = an.M(2.0f) + this.H;
        Drawable k = ord.k3.k();
        if (k != null) {
            k.setBounds(width, M, this.e + width, this.f + M);
            k.draw(canvas);
        }
        Point point = an.q;
        int i = point.x;
        int i2 = point.y;
        if (getParent() instanceof View) {
            View view = (View) getParent();
            i = view.getMeasuredWidth();
            i2 = view.getMeasuredHeight();
        }
        krd krdVar = this.y;
        Drawable drawable = krdVar != null ? krdVar.getDrawable("drawableMsgInMedia") : null;
        if (drawable == null) {
            drawable = ord.R0("drawableMsgInMedia");
        }
        vg7 vg7Var = (vg7) drawable;
        vg7Var.o((int) getY(), i, i2);
        vg7Var.setBounds(width, 0, this.e + width, this.f);
        if (ord.h1(krdVar)) {
            int i3 = this.f;
            if (this.P == null) {
                this.P = new Paint(1);
                Paint paint = new Paint(1);
                this.Q = paint;
                paint.setStyle(Paint.Style.STROKE);
            }
            this.P.setColor(gr2.l(ord.u0(ord.ya, krdVar), ord.u0(ord.oa, krdVar)));
            this.Q.setColor(ord.u0(ord.qa, krdVar));
            this.Q.setStrokeWidth(an.O(0.6f));
            float M2 = an.M(pxa.U0);
            float strokeWidth = this.Q.getStrokeWidth() / 2.0f;
            RectF rectF = an.P;
            rectF.set(width + strokeWidth, strokeWidth, (this.e + width) - strokeWidth, i3 - strokeWidth);
            canvas.drawRoundRect(rectF, M2, M2, this.P);
        } else {
            vg7Var.draw(canvas);
        }
        e4a e4aVar = this.N;
        if (e4aVar != null) {
            int i4 = this.O;
            int i5 = pxa.U0;
            if (i4 != i5) {
                this.O = i5;
                ord.F1(e4aVar, i5, i5);
            }
            e4aVar.setBounds(an.M(2.0f) + width, an.M(2.0f), (this.e + width) - an.M(2.0f), this.f - an.M(2.0f));
            e4aVar.draw(canvas);
        }
        int i6 = this.L;
        float f = width + i6;
        float f2 = i6;
        float f3 = this.e - (i6 << 1);
        float f4 = this.H - i6;
        ImageReceiver imageReceiver = this.I;
        imageReceiver.h0(f, f2, f3, f4);
        imageReceiver.g(canvas);
        ord.i2.setColor(ord.u0(ord.Pc, krdVar));
        ord.i2.linkColor = ord.u0(ord.Rc, krdVar);
        canvas.save();
        int M3 = an.M(this.J ? 14.0f : 11.0f) + width;
        this.h = M3;
        float f5 = M3;
        int M4 = an.M(11.0f) + M;
        this.n = M4;
        canvas.translate(f5, M4);
        if (this.s.g(canvas)) {
            invalidate();
        }
        StaticLayout staticLayout = this.a;
        if (staticLayout != null) {
            staticLayout.draw(canvas);
        }
        canvas.restore();
        canvas.restore();
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        StaticLayout staticLayout = this.a;
        if (staticLayout != null) {
            accessibilityNodeInfo.setText(staticLayout.getText());
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), an.M(8.0f) + this.f);
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x012f  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0180  */
    /* JADX WARN: Removed duplicated region for block: B:54:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z;
        e4a e4aVar;
        ws0 ws0Var;
        boolean z2;
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        if (this.a != null) {
            if (motionEvent.getAction() == 0 || (this.r != null && motionEvent.getAction() == 1)) {
                if (motionEvent.getAction() == 0) {
                    a();
                    try {
                        int i = (int) (y - this.n);
                        int lineForVertical = this.a.getLineForVertical(i);
                        float f = (int) (x - this.h);
                        int offsetForHorizontal = this.a.getOffsetForHorizontal(lineForVertical, f);
                        float lineLeft = this.a.getLineLeft(lineForVertical);
                        if (lineLeft > f || lineLeft + this.a.getLineWidth(lineForVertical) < f) {
                            a();
                        } else {
                            Spannable spannable = (Spannable) this.a.getText();
                            ClickableSpan[] clickableSpanArr = (ClickableSpan[]) spannable.getSpans(offsetForHorizontal, offsetForHorizontal, ClickableSpan.class);
                            if (clickableSpanArr.length != 0) {
                                a();
                                this.r = new qj6(clickableSpanArr[0], this.y, f, i, 0);
                                try {
                                    try {
                                        int spanStart = spannable.getSpanStart(clickableSpanArr[0]);
                                        fj6 b = this.r.b();
                                        b.d(this.a, spanStart, 0.0f);
                                        this.a.getSelectionPath(spanStart, spannable.getSpanEnd(clickableSpanArr[0]), b);
                                    } catch (Exception e) {
                                        mk4.g(e, true);
                                    }
                                    this.s.a(this.r, null);
                                    invalidate();
                                    z = true;
                                } catch (Exception e2) {
                                    e = e2;
                                    z2 = true;
                                    a();
                                    mk4.g(e, true);
                                    z = z2;
                                    e4aVar = this.N;
                                    if (e4aVar != null) {
                                    }
                                    if (z) {
                                    }
                                }
                            } else {
                                a();
                            }
                        }
                    } catch (Exception e3) {
                        e = e3;
                        z2 = false;
                    }
                } else {
                    qj6 qj6Var = this.r;
                    if (qj6Var != null) {
                        try {
                            ClickableSpan clickableSpan = (ClickableSpan) qj6Var.i;
                            if (clickableSpan instanceof pce) {
                                String url = ((pce) clickableSpan).getURL();
                                if ((url.startsWith("@") || url.startsWith("#") || url.startsWith("/") || url.startsWith("$")) && (ws0Var = this.w) != null) {
                                    ((ue1) ws0Var).h(url);
                                }
                            } else if (clickableSpan instanceof URLSpan) {
                                ws0 ws0Var2 = this.w;
                                if (ws0Var2 != null) {
                                    ((ue1) ws0Var2).h(((URLSpan) clickableSpan).getURL());
                                }
                            } else if (clickableSpan != null) {
                                clickableSpan.onClick(this);
                            }
                        } catch (Exception e4) {
                            mk4.g(e4, true);
                        }
                        a();
                        z = true;
                    }
                }
                e4aVar = this.N;
                if (e4aVar != null) {
                    if (!z && y > 0.0f && motionEvent.getAction() == 0 && isClickable()) {
                        e4aVar.setState(new int[]{R.attr.state_pressed, R.attr.state_enabled});
                        e4aVar.setHotspot(motionEvent.getX(), motionEvent.getY());
                        invalidate();
                    } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                        e4aVar.setState(new int[0]);
                        invalidate();
                        if (!z && motionEvent.getAction() == 1) {
                            performClick();
                        }
                    }
                    z = true;
                }
                return !z || super.onTouchEvent(motionEvent);
            }
            if (motionEvent.getAction() == 3) {
                a();
            }
        }
        z = false;
        e4aVar = this.N;
        if (e4aVar != null) {
        }
        if (z) {
            return true;
        }
    }

    public void setAnimating(boolean z) {
        this.M = z;
    }

    public void setDelegate(ws0 ws0Var) {
        this.w = ws0Var;
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return drawable == this.N || super.verifyDrawable(drawable);
    }
}
