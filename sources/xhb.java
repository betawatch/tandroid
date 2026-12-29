// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.text.Layout;
import android.text.SpannableString;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.view.View;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class xhb extends View implements rle {
    public static Object M;
    public static Vector N;
    public float H;
    public int I;
    public CharSequence J;
    public int K;
    public ValueAnimator L;
    public final y73 a;
    public final TextPaint b;
    public final PorterDuffColorFilter c;
    public StaticLayout d;
    public float e;
    public jn f;
    public final uh6 h;
    private final Path n;
    public final ArrayList r;
    public final ArrayList s;
    public boolean w;
    public boolean x;
    public final Object y;

    public xhb(Context context, int i, TLObject tLObject, Object obj, boolean z, ArrayList arrayList, y73 y73Var) {
        super(context);
        Vector vector;
        this.K = -12;
        this.a = y73Var;
        setMinimumWidth(nm.M(196.0f));
        setPadding(nm.M(13.0f), nm.M(8.0f), nm.M(13.0f), nm.M(8.0f));
        int i2 = yle.c6;
        qw9 W = yle.W(yle.u0(i2, y73Var), 0, 8);
        wme M2 = ane.M(i2);
        setBackground(W);
        ane.j(this, W, null, M2, y73Var);
        setClickable(true);
        TextPaint textPaint = new TextPaint(1);
        this.b = textPaint;
        textPaint.setTextSize(nm.M(13.0f));
        int i3 = yle.y8;
        textPaint.setColor(yle.u0(i3, y73Var));
        this.c = new PorterDuffColorFilter(yle.u0(i3, y73Var), PorterDuff.Mode.SRC_IN);
        uh6 uh6Var = new uh6(y73Var);
        this.h = uh6Var;
        uh6Var.setCallback(this);
        uh6Var.f(yle.q1(0.2f, -1), yle.q1(0.05f, -1));
        Path path = new Path();
        this.n = path;
        uh6Var.l(path);
        uh6Var.j(4.0f);
        boolean[] zArr = {true};
        this.y = obj;
        if (!z) {
            this.w = true;
            this.x = false;
            ArrayList arrayList2 = new ArrayList();
            this.s = arrayList2;
            arrayList2.addAll(arrayList);
            if (this.s.size() == 1) {
                zz6.e0(i).n0((oac) this.s.get(0), 0, false, false, new whb(this, (byte) 0));
                return;
            } else {
                set(this.s.size());
                a(false);
                return;
            }
        }
        this.r = new ArrayList();
        this.s = new ArrayList();
        this.w = false;
        this.x = false;
        h0e h0eVar = new h0e();
        if (tLObject instanceof TLRPC.Photo) {
            TLRPC.Photo photo = (TLRPC.Photo) tLObject;
            cbc cbcVar = new cbc();
            w8c w8cVar = new w8c((byte) 0);
            cbcVar.id = w8cVar;
            w8cVar.id = photo.id;
            w8cVar.access_hash = photo.access_hash;
            byte[] bArr = photo.file_reference;
            w8cVar.file_reference = bArr;
            if (bArr == null) {
                w8cVar.file_reference = new byte[0];
            }
            h0eVar.media = cbcVar;
        } else if (tLObject instanceof TLRPC.Document) {
            TLRPC.Document document = (TLRPC.Document) tLObject;
            bbc bbcVar = new bbc();
            z5c z5cVar = new z5c((byte) 0);
            bbcVar.id = z5cVar;
            z5cVar.id = document.id;
            z5cVar.access_hash = document.access_hash;
            byte[] bArr2 = document.file_reference;
            z5cVar.file_reference = bArr2;
            if (bArr2 == null) {
                z5cVar.file_reference = new byte[0];
            }
            h0eVar.media = bbcVar;
        }
        vv0 vv0Var = new vv0(this, obj, arrayList, zArr, i);
        if (M != obj || (vector = N) == null) {
            ConnectionsManager.getInstance(i).sendRequest(h0eVar, new vi(obj, i, (Object) h0eVar, (Object) vv0Var, (byte) 10));
        } else {
            zArr[0] = false;
            vv0Var.run(vector, null);
        }
    }

    private void set(juc jucVar) {
        CharSequence charSequence;
        SpannableString spannableString = new SpannableString("x " + jucVar.set.title);
        spannableString.setSpan(new bt4(yle.Rc, this.h.a), 0, spannableString.length(), 33);
        spannableString.setSpan(new s6f(nm.o()), 0, spannableString.length(), 33);
        TLRPC.Document document = jucVar.cover;
        if (document == null && (jucVar instanceof luc)) {
            ArrayList<TLRPC.Document> arrayList = ((luc) jucVar).documents;
            for (int i = 0; i < arrayList.size(); i++) {
                if (arrayList.get(i).id == jucVar.set.thumb_document_id) {
                    document = arrayList.get(i);
                }
            }
            if (document == null && !arrayList.isEmpty()) {
                document = arrayList.get(0);
            }
        }
        if (document != null) {
            spannableString.setSpan(new nn(document, this.b.getFontMetricsInt()), 0, 1, 33);
            charSequence = spannableString;
        } else {
            charSequence = spannableString.subSequence(2, spannableString.length());
        }
        setText(nm.L2(this.w ? this.x ? fj6.M0(2131744111, null) : fj6.M0(2131744116, null) : fj6.M0(2131744108, null), charSequence, "%s"));
    }

    public final void a(boolean z) {
        ValueAnimator valueAnimator = this.L;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        if (!z) {
            this.H = 1.0f;
            invalidate();
            post(new qwa(this, (byte) 29));
        } else {
            this.L = ValueAnimator.ofFloat(this.H, 1.0f);
            this.L.addUpdateListener(new e40(this, this.d == null || Math.abs(getMeasuredHeight() - (getPaddingBottom() + (this.d.getHeight() + getPaddingTop()))) > nm.M(3.0f), (byte) 9));
            this.L.setInterpolator(i63.h);
            this.L.setStartDelay(150L);
            this.L.setDuration(400L);
            this.L.start();
        }
    }

    public final /* synthetic */ void b(TLRPC.TL_messages_stickerSet tL_messages_stickerSet) {
        set(tL_messages_stickerSet);
        a(false);
    }

    public final void c(TLObject tLObject, Object obj, ArrayList arrayList, boolean[] zArr, int i) {
        ArrayList arrayList2;
        ArrayList arrayList3;
        if (tLObject instanceof Vector) {
            Vector vector = (Vector) tLObject;
            M = obj;
            N = vector;
            int i2 = 0;
            while (true) {
                int size = vector.objects.size();
                arrayList2 = this.s;
                arrayList3 = this.r;
                if (i2 >= size) {
                    break;
                }
                juc jucVar = (juc) vector.objects.get(i2);
                arrayList3.add(jucVar);
                TLRPC.StickerSet stickerSet = jucVar.set;
                if (stickerSet != null) {
                    arrayList2.add(zz6.c0(stickerSet));
                    TLRPC.StickerSet stickerSet2 = jucVar.set;
                    if (stickerSet2.emojis) {
                        this.w = true;
                    } else if (!stickerSet2.masks) {
                        this.x = true;
                    }
                }
                i2++;
            }
            int size2 = (arrayList != null ? arrayList.size() : 0) + (arrayList3 == null ? 0 : arrayList3.size());
            if (arrayList2 != null && arrayList != null && !arrayList.isEmpty()) {
                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                    oac oacVar = (oac) arrayList.get(i3);
                    long j = oacVar.id;
                    int i4 = 0;
                    while (true) {
                        if (i4 >= arrayList2.size()) {
                            arrayList2.add(oacVar);
                            break;
                        } else if (((oac) arrayList2.get(i4)).id != j) {
                            i4++;
                        }
                    }
                }
                this.w = true;
            }
            if (size2 != 1) {
                set(size2);
            } else if (arrayList3.size() >= 1) {
                set((juc) arrayList3.get(0));
            } else {
                if (arrayList != null && arrayList.size() >= 1) {
                    zArr[0] = false;
                    zz6.e0(i).n0((oac) arrayList.get(0), 0, false, false, new whb(this, (byte) 1));
                    return;
                }
                set(0);
            }
            a(zArr[0]);
        }
    }

    public final /* synthetic */ void d(TLRPC.TL_messages_stickerSet tL_messages_stickerSet) {
        set(tL_messages_stickerSet);
        a(true);
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        float f = this.H;
        if (f < 1.0f) {
            uh6 uh6Var = this.h;
            uh6Var.setAlpha((int) ((1.0f - f) * 255.0f));
            this.n.rewind();
            Path path = this.n;
            float paddingLeft = getPaddingLeft();
            float paddingTop = getPaddingTop();
            float measuredWidth = getMeasuredWidth() - getPaddingRight();
            float M2 = nm.M(12.0f) + getPaddingTop();
            Path.Direction direction = Path.Direction.CW;
            path.addRect(paddingLeft, paddingTop, measuredWidth, M2, direction);
            this.n.addRect(getPaddingLeft(), nm.M(16.0f) + getPaddingTop(), (((getMeasuredWidth() - getPaddingRight()) - getPaddingLeft()) * 0.46f) + getPaddingLeft(), nm.M(28.0f) + getPaddingTop(), direction);
            uh6Var.draw(canvas);
            invalidate();
        }
        if (this.d != null) {
            if (this.H > 0.0f) {
                canvas.save();
                canvas.translate(getPaddingLeft() - (fj6.a0 ? 0.0f : this.e), getPaddingTop());
                this.b.setAlpha((int) (this.H * 255.0f));
                this.d.draw(canvas);
                nn.drawAnimatedEmojis(canvas, this.d, this.f, 0.0f, null, 0.0f, 0.0f, 0.0f, this.H, this.c);
                canvas.restore();
            }
        }
    }

    public f24 getAlert() {
        ArrayList arrayList = this.s;
        if (arrayList != null) {
            return new f24(null, getContext(), this.a, arrayList);
        }
        int i = -this.K;
        this.K = i;
        nm.F3(i, this, null);
        oy0.H.a();
        return null;
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        boolean z = View.MeasureSpec.getMode(i) == 1073741824;
        int paddingTop = getPaddingTop();
        int M2 = nm.M(29.0f);
        StaticLayout staticLayout = this.d;
        setMeasuredDimension(z ? View.MeasureSpec.getSize(i) : getMinimumWidth(), getPaddingBottom() + nm.Y1(this.H, M2, staticLayout == null ? nm.M(29.0f) : staticLayout.getHeight()) + paddingTop);
        int size = (View.MeasureSpec.getSize(i) - getPaddingLeft()) - getPaddingRight();
        if (z) {
            CharSequence charSequence = this.J;
            if (charSequence == null && (this.d == null || this.I == size)) {
                return;
            }
            if (charSequence == null) {
                charSequence = this.d.getText();
            }
            setText(charSequence);
            this.J = null;
            this.I = size;
        }
    }

    public void setText(CharSequence charSequence) {
        if (getMeasuredWidth() <= 0) {
            this.J = charSequence;
            return;
        }
        int measuredWidth = (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight();
        if (measuredWidth <= 0) {
            this.J = charSequence;
            return;
        }
        StaticLayout staticLayout = new StaticLayout(charSequence, this.b, measuredWidth, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
        this.d = staticLayout;
        this.e = staticLayout.getLineCount() > 0 ? this.d.getLineLeft(0) : 0.0f;
        if (this.d.getLineCount() > 0) {
            this.d.getLineWidth(0);
        }
        this.f = nn.update(0, this, this.f, this.d);
    }

    @Override // rle
    public final void updateColors() {
        try {
            TextPaint textPaint = this.b;
            if (textPaint != null) {
                textPaint.setColor(yle.u0(yle.y8, this.a));
                invalidate();
            }
        } catch (Exception e) {
            ug4.g(e, true);
        }
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return drawable == this.h || super.verifyDrawable(drawable);
    }

    @Override // rle
    public final void addColorKeys(HashSet hashSet) {
    }

    private void set(TLRPC.TL_messages_stickerSet tL_messages_stickerSet) {
        TLRPC.Document document;
        CharSequence charSequence;
        String M0;
        if (tL_messages_stickerSet == null) {
            return;
        }
        SpannableString spannableString = new SpannableString("x " + tL_messages_stickerSet.set.title);
        spannableString.setSpan(new bt4(yle.Rc, this.h.a), 0, spannableString.length(), 33);
        spannableString.setSpan(new s6f(nm.o()), 0, spannableString.length(), 33);
        ArrayList<TLRPC.Document> arrayList = tL_messages_stickerSet.documents;
        int i = 0;
        while (true) {
            if (i >= arrayList.size()) {
                document = null;
                break;
            } else {
                if (arrayList.get(i).id == tL_messages_stickerSet.set.thumb_document_id) {
                    document = arrayList.get(i);
                    break;
                }
                i++;
            }
        }
        if (document == null && !arrayList.isEmpty()) {
            document = arrayList.get(0);
        }
        if (document != null) {
            spannableString.setSpan(new nn(document, this.b.getFontMetricsInt()), 0, 1, 33);
            charSequence = spannableString;
        } else {
            charSequence = spannableString.subSequence(2, spannableString.length());
        }
        if (!this.w) {
            M0 = fj6.M0(2131744108, null);
        } else if (this.x) {
            M0 = fj6.M0(2131744111, null);
        } else {
            M0 = fj6.M0(2131744116, null);
        }
        setText(nm.L2(M0, charSequence, "%s"));
    }

    private void set(int i) {
        boolean z = this.w;
        uh6 uh6Var = this.h;
        if (!z) {
            setText(nm.S2(fj6.G(i, "StoryContainsStickers", new Object[0]), 0, yle.u0(yle.Rc, uh6Var.a), null, null));
        } else if (this.x) {
            setText(nm.S2(fj6.G(i, "StoryContainsStickersEmoji", new Object[0]), 0, yle.u0(yle.Rc, uh6Var.a), null, null));
        } else {
            setText(nm.S2(fj6.G(i, "StoryContainsEmoji", new Object[0]), 0, yle.u0(yle.Rc, uh6Var.a), null, null));
        }
    }
}
