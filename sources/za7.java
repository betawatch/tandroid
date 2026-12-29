// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.text.Layout;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class za7 extends FrameLayout implements ax7, rle {
    public int H;
    public int I;
    public int J;
    public CharSequence K;
    public int L;
    public SpannableStringBuilder M;
    public int N;
    public boolean O;
    public ValueAnimator P;
    public float Q;
    public Rect R;
    public Rect S;
    public final int a;
    public oac b;
    public final Rect c;
    public cn d;
    public boolean e;
    public final uh6 f;
    public final TextPaint h;
    public final CharSequence n;
    public StaticLayout r;
    public final String s;
    public SpannableStringBuilder w;
    public StaticLayout x;
    public int y;

    public za7(int i, int i2, ule uleVar, Context context, ArrayList arrayList) {
        super(context);
        String str;
        TLRPC.Document document;
        TLRPC.TL_messages_stickerSet o0;
        TLRPC.StickerSet stickerSet;
        ArrayList<TLRPC.Document> arrayList2;
        this.c = new Rect();
        this.e = false;
        this.N = -1;
        this.O = true;
        this.Q = 0.0f;
        this.a = i;
        int i3 = yle.c6;
        qw9 W = yle.W(yle.u0(i3, uleVar), 0, 16);
        wme M = ane.M(i3);
        setBackground(W);
        ane.j(this, W, null, M, uleVar);
        TextPaint textPaint = new TextPaint(1);
        this.h = textPaint;
        textPaint.setTextSize(nm.M(13.0f));
        textPaint.setColor(yle.u0(yle.y8, uleVar));
        if (arrayList.size() > 1) {
            SpannableStringBuilder X2 = nm.X2(i2 == 0 ? fj6.G(arrayList.size(), "MessageContainsEmojiPacks", new Object[0]) : fj6.G(arrayList.size(), "MessageContainsReactionsPacks", new Object[0]));
            this.n = X2;
            s6f[] s6fVarArr = (s6f[]) X2.getSpans(0, X2.length(), s6f.class);
            for (int i4 = 0; s6fVarArr != null && i4 < s6fVarArr.length; i4++) {
                int spanStart = X2.getSpanStart(s6fVarArr[i4]);
                int spanEnd = X2.getSpanEnd(s6fVarArr[i4]);
                X2.removeSpan(s6fVarArr[i4]);
                X2.setSpan(new zv4(this), spanStart, spanEnd, 33);
            }
            return;
        }
        if (arrayList.size() != 1) {
            if (i2 == 4) {
                this.n = nm.S2(fj6.M0(2131744285, null), yle.Rc, 2, null, uleVar);
                return;
            }
            return;
        }
        String M0 = i2 == 0 ? fj6.M0(2131748203, null) : i2 == 3 ? fj6.M0(2131748199, null) : fj6.M0(2131748198, null);
        String[] split = M0.split("%s");
        if (split.length <= 1) {
            this.n = M0;
            return;
        }
        oac oacVar = (oac) arrayList.get(0);
        this.b = oacVar;
        if (oacVar == null || (o0 = zz6.e0(i).o0(this.b, false)) == null || (stickerSet = o0.set) == null) {
            str = null;
            document = null;
        } else {
            str = stickerSet.title;
            int i5 = 0;
            while (true) {
                ArrayList<TLRPC.Document> arrayList3 = o0.documents;
                if (arrayList3 == null || i5 >= arrayList3.size()) {
                    break;
                }
                if (o0.documents.get(i5).id == o0.set.thumb_document_id) {
                    document = o0.documents.get(i5);
                    break;
                }
                i5++;
            }
            document = null;
            if (document == null && (arrayList2 = o0.documents) != null && arrayList2.size() > 0) {
                document = o0.documents.get(0);
            }
        }
        if (str == null || document == null) {
            this.n = split[0];
            this.s = split[1];
            uh6 uh6Var = new uh6(uleVar);
            this.f = uh6Var;
            uh6Var.l = yle.A8;
            uh6Var.m = yle.c6;
            uh6Var.j(4.0f);
            return;
        }
        SpannableString spannableString = new SpannableString(dc7.V(document));
        spannableString.setSpan(new xa7(this, document, this.h.getFontMetricsInt()), 0, spannableString.length(), 33);
        cn l = cn.l(i, 0, document);
        this.d = l;
        ane.x(this, l, yle.h6, uleVar, PorterDuff.Mode.SRC_IN);
        this.d.b(this);
        SpannableString spannableString2 = new SpannableString(str);
        spannableString2.setSpan(new zv4(this), 0, spannableString2.length(), 33);
        this.n = new SpannableStringBuilder().append((CharSequence) split[0]).append((CharSequence) spannableString).append(' ').append((CharSequence) spannableString2).append((CharSequence) split[1]);
        this.Q = 1.0f;
        this.b = null;
    }

    public final int a(int i, boolean z) {
        int i2;
        float f;
        if (i <= 0) {
            return 0;
        }
        CharSequence charSequence = this.K;
        TextPaint textPaint = this.h;
        CharSequence charSequence2 = this.n;
        if (charSequence2 != charSequence || this.J != i) {
            if (charSequence2 != null) {
                StaticLayout staticLayout = new StaticLayout(charSequence2, 0, charSequence2.length(), textPaint, Math.max(i, 0), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                this.r = staticLayout;
                uh6 uh6Var = this.f;
                if (uh6Var != null && this.S == null) {
                    int lineCount = staticLayout.getLineCount() - 1;
                    this.y = nm.M(2.0f) + ((int) this.r.getPrimaryHorizontal(charSequence2.length()));
                    this.H = this.r.getLineTop(lineCount);
                    this.I = r3 - this.H;
                    float min = Math.min(nm.M(100.0f), this.r.getWidth() - this.y);
                    Rect rect = this.R;
                    if (rect == null) {
                        rect = new Rect();
                        this.R = rect;
                    }
                    int i3 = this.y;
                    rect.set(i3, this.H, (int) (i3 + min), r3);
                    uh6Var.setBounds(this.R);
                    this.e = true;
                }
            } else {
                this.r = null;
                this.e = false;
            }
            this.K = charSequence2;
            this.J = i;
        }
        SpannableStringBuilder spannableStringBuilder = this.w;
        if (spannableStringBuilder != this.M || this.L != i) {
            if (spannableStringBuilder != null) {
                SpannableStringBuilder spannableStringBuilder2 = this.w;
                i2 = i;
                this.x = new StaticLayout(spannableStringBuilder2, 0, spannableStringBuilder2.length(), textPaint, i2, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
            } else {
                i2 = i;
                this.x = null;
            }
            this.M = this.w;
            this.L = i2;
        }
        StaticLayout staticLayout2 = this.r;
        int height = staticLayout2 != null ? staticLayout2.getHeight() : 0;
        if (this.x != null) {
            f = (r14.getHeight() - this.I) * (z ? 1.0f : this.Q);
        } else {
            f = 0.0f;
        }
        return height + ((int) f);
    }

    @Override // rle
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(yle.y8));
    }

    /* JADX WARN: Code restructure failed: missing block: B:48:0x0047, code lost:
    
        r2 = null;
     */
    @Override // ax7
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        String str;
        TLRPC.Document document;
        ArrayList<TLRPC.Document> arrayList;
        if (i != ex7.D0 || this.b == null) {
            return;
        }
        int i3 = this.a;
        TLRPC.TL_messages_stickerSet o0 = zz6.e0(i3).o0(this.b, false);
        if (o0 != null) {
            TLRPC.StickerSet stickerSet = o0.set;
            if (stickerSet != null) {
                str = stickerSet.title;
                int i4 = 0;
                while (true) {
                    ArrayList<TLRPC.Document> arrayList2 = o0.documents;
                    if (arrayList2 == null || i4 >= arrayList2.size()) {
                        break;
                    }
                    if (o0.documents.get(i4).id == o0.set.thumb_document_id) {
                        document = o0.documents.get(i4);
                        break;
                    }
                    i4++;
                }
                if (document == null && (arrayList = o0.documents) != null && arrayList.size() > 0) {
                    document = o0.documents.get(0);
                }
            } else {
                str = null;
                document = null;
            }
            if (str == null || document == null) {
                return;
            }
            cn l = cn.l(i3, 0, document);
            this.d = l;
            l.b(this);
            invalidate();
            SpannableString spannableString = new SpannableString(" ");
            spannableString.setSpan(new pi2(this, (byte) 1), 0, 1, 33);
            SpannableString spannableString2 = new SpannableString(dc7.V(document));
            spannableString2.setSpan(new ya7(this, document, this.h.getFontMetricsInt()), 0, spannableString2.length(), 33);
            SpannableString spannableString3 = new SpannableString(str);
            spannableString3.setSpan(new zv4(this), 0, spannableString3.length(), 33);
            this.w = new SpannableStringBuilder().append((CharSequence) spannableString).append((CharSequence) spannableString2).append(' ').append((CharSequence) spannableString3).append((CharSequence) this.s);
            int measuredHeight = (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom();
            int a = a((this.N - getPaddingLeft()) - getPaddingRight(), true);
            if (this.R != null && this.x != null) {
                if (this.S == null) {
                    this.S = new Rect();
                }
                StaticLayout staticLayout = this.x;
                float primaryHorizontal = staticLayout.getPrimaryHorizontal(staticLayout.getLineEnd(0));
                Rect rect = this.S;
                Rect rect2 = this.R;
                rect.set(rect2.left, rect2.top, (int) primaryHorizontal, rect2.bottom);
            }
            this.b = null;
            ValueAnimator valueAnimator = this.P;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            boolean z = Math.abs(measuredHeight - a) > nm.M(3.0f);
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.Q, 1.0f);
            this.P = ofFloat;
            ofFloat.addUpdateListener(new e40(this, z, (byte) 5));
            this.P.setInterpolator(i63.h);
            this.P.setStartDelay(150L);
            this.P.setDuration(400L);
            this.P.start();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        cn cnVar = this.d;
        if (cnVar != null) {
            cnVar.b(this);
        }
        ex7.f(this.a).b(this, ex7.D0);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        cn cnVar = this.d;
        if (cnVar != null) {
            cnVar.o(this);
        }
        ex7.f(this.a).n(this, ex7.D0);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Rect rect;
        super.onDraw(canvas);
        if (this.r != null) {
            canvas.save();
            canvas.translate(getPaddingLeft(), getPaddingTop());
            TextPaint textPaint = this.h;
            textPaint.setAlpha(ex7.d4);
            this.r.draw(canvas);
            uh6 uh6Var = this.f;
            if (uh6Var != null && this.e) {
                uh6Var.setAlpha((int) ((1.0f - this.Q) * 255.0f));
                Rect rect2 = this.R;
                if (rect2 != null && (rect = this.S) != null) {
                    float f = this.Q;
                    Rect rect3 = nm.Q;
                    nm.a2(rect2, rect, f, rect3);
                    uh6Var.setBounds(rect3);
                }
                uh6Var.draw(canvas);
                invalidate();
            }
            if (this.x != null) {
                canvas.save();
                canvas.translate(0.0f, this.H);
                textPaint.setAlpha((int) (this.Q * 255.0f));
                this.x.draw(canvas);
                canvas.restore();
            }
            cn cnVar = this.d;
            if (cnVar != null) {
                cnVar.setAlpha((int) (this.Q * 255.0f));
                this.d.setBounds(this.c);
                this.d.draw(canvas);
            }
            canvas.restore();
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int i3;
        setPadding(nm.M(13.0f), nm.M(8.0f), nm.M(13.0f), nm.M(8.0f));
        int size = View.MeasureSpec.getSize(i);
        if (this.O && (i3 = this.N) > 0) {
            size = Math.min(size, i3);
        }
        this.N = size;
        int paddingLeft = (size - getPaddingLeft()) - getPaddingRight();
        if (paddingLeft < 0) {
            paddingLeft = 0;
        }
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(getPaddingBottom() + getPaddingTop() + a(paddingLeft, false), TLObject.FLAG_30));
    }

    @Override // rle
    public final void updateColors() {
        TextPaint textPaint = this.h;
        if (textPaint != null) {
            try {
                int alpha = textPaint.getAlpha();
                textPaint.setColor(yle.v0(null, yle.y8, false));
                textPaint.setAlpha(alpha);
                invalidate();
            } catch (Exception e) {
                ug4.g(e, true);
            }
        }
    }
}
