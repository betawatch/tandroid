// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.o;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class vv extends View implements yrb {
    public final tm5 a;
    public final qx b;
    public ow c;
    public ow d;
    public boolean e;
    public boolean f;
    public final ImageReceiver h;
    public mx n;
    public TLObject r;
    public final int s;
    public final int w;
    public int x;

    public vv(Activity activity, tm5 tm5Var, qx qxVar) {
        super(activity);
        this.s = pl.M(18.0f);
        this.w = pl.M(10.0f);
        this.a = tm5Var;
        this.b = qxVar;
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.h = imageReceiver;
        imageReceiver.q0(pl.M(6.0f));
    }

    @Override // yrb
    public final void k(ArrayList arrayList) {
        ow owVar = this.c;
        if (owVar != null) {
            arrayList.add(owVar);
        }
        ow owVar2 = this.d;
        if (owVar2 != null) {
            arrayList.add(owVar2);
        }
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ow owVar = this.c;
        if (owVar != null) {
            owVar.k(this);
        }
        ow owVar2 = this.d;
        if (owVar2 != null) {
            owVar2.k(this);
        }
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ow owVar = this.c;
        if (owVar != null) {
            owVar.h(this);
        }
        ow owVar2 = this.d;
        if (owVar2 != null) {
            owVar2.h(this);
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        int i;
        if (this.n != null) {
            if (this.f) {
                this.h.h(canvas, null);
            }
            canvas.save();
            canvas.translate(this.s, pl.M(10.0f));
            ow owVar = this.c;
            tm5 tm5Var = this.a;
            int i2 = 0;
            if (owVar != null) {
                o.s(tm5Var, canvas, this, 0);
                this.c.d(canvas, this);
                i = 1;
            } else {
                i = 0;
            }
            if (this.d != null) {
                canvas.translate(0.0f, this.x);
                o.s(tm5Var, canvas, this, i);
                this.d.d(canvas, this);
            }
            canvas.restore();
            if (this.e) {
                qx qxVar = this.b;
                float M = (qxVar == null || !qxVar.H) ? pl.M(17.0f) : 0.0f;
                float measuredHeight = getMeasuredHeight() - 1;
                int measuredWidth = getMeasuredWidth();
                if (qxVar != null && qxVar.H) {
                    i2 = pl.M(17.0f);
                }
                canvas.drawLine(M, measuredHeight, measuredWidth - i2, getMeasuredHeight() - 1, o.t1);
            }
        }
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        CharSequence g;
        CharSequence g2;
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName("android.widget.TextView");
        accessibilityNodeInfo.setEnabled(true);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        ow owVar = this.c;
        qx qxVar = this.b;
        tm5 tm5Var = this.a;
        if (owVar != null && (g2 = o.g(tm5Var, qxVar, owVar)) != null) {
            spannableStringBuilder.append(g2);
        }
        ow owVar2 = this.d;
        if (owVar2 != null && (g = o.g(tm5Var, qxVar, owVar2)) != null) {
            if (spannableStringBuilder.length() > 0) {
                spannableStringBuilder.append((CharSequence) ", ");
            }
            spannableStringBuilder.append(g);
        }
        if (spannableStringBuilder.length() == 0) {
            return;
        }
        spannableStringBuilder.append((CharSequence) ", ").append((CharSequence) qf6.M0(2131754853, null));
        accessibilityNodeInfo.setText(spannableStringBuilder);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        ImageReceiver imageReceiver;
        int i3;
        int i4;
        int i5;
        float f;
        int i6;
        int i7;
        String format;
        int size = View.MeasureSpec.getSize(i);
        mx mxVar = this.n;
        this.e = mxVar.b != mxVar.a.articles.size() - 1;
        mx mxVar2 = this.n;
        TL_iv.pageRelatedArticle pagerelatedarticle = mxVar2.a.articles.get(mxVar2.b);
        int M = pl.M(mka.U0 - 16);
        long j = pagerelatedarticle.photo_id;
        qx qxVar = this.b;
        TLRPC.Photo e = j != 0 ? qxVar != null ? px.e(qxVar.F, j) : px.d(j, this.r) : null;
        ImageReceiver imageReceiver2 = this.h;
        if (e != null) {
            this.f = true;
            TLRPC.PhotoSize x = qe4.x(e.sizes, pl.Z0(false), false, null, false);
            TLRPC.PhotoSize x2 = qe4.x(e.sizes, 80, true, null, false);
            if (x == x2) {
                x2 = null;
            }
            imageReceiver2.Z(er5.i(x, e), "64_64", er5.i(x2, e), "64_64_b", null, x.size, null, this.r, 1);
            imageReceiver = imageReceiver2;
        } else {
            imageReceiver = imageReceiver2;
            this.f = false;
        }
        int M2 = pl.M(60.0f);
        int M3 = size - pl.M(36.0f);
        if (this.f) {
            float M4 = pl.M(44.0f);
            imageReceiver.i0((size - r5) - pl.M(8.0f), pl.M(8.0f), M4, M4);
            M3 = (int) (M3 - (imageReceiver.N0 + pl.M(6.0f)));
        }
        int M5 = pl.M(18.0f);
        String str = pagerelatedarticle.title;
        if (str != null) {
            i4 = M3;
            i5 = 1;
            i3 = M2;
            f = 6.0f;
            this.c = o.n(this.a, this, str, null, i4, this.w, this.n, Layout.Alignment.ALIGN_NORMAL, 3, this.b);
        } else {
            i3 = M2;
            i4 = M3;
            i5 = 1;
            f = 6.0f;
        }
        ow owVar = this.c;
        int i8 = this.s;
        int i9 = this.w;
        if (owVar != null) {
            int lineCount = owVar.d.getLineCount();
            i6 = 4 - lineCount;
            this.x = ep9.v(f, this.c.d.getHeight(), M);
            M5 = this.c.d.getHeight() + M5;
            int i10 = 0;
            while (true) {
                if (i10 >= lineCount) {
                    i7 = 0;
                    break;
                } else {
                    if (this.c.d.getLineLeft(i10) != 0.0f) {
                        i7 = i5;
                        break;
                    }
                    i10++;
                }
            }
            ow owVar2 = this.c;
            owVar2.s = i8;
            owVar2.w = i9;
        } else {
            this.x = 0;
            i6 = 4;
            i7 = 0;
        }
        int i11 = i6;
        if (pagerelatedarticle.published_date != 0 && !TextUtils.isEmpty(pagerelatedarticle.author)) {
            String format2 = qf6.D0().h0().format(pagerelatedarticle.published_date * 1000);
            String str2 = pagerelatedarticle.author;
            Object[] objArr = new Object[2];
            objArr[0] = format2;
            objArr[i5] = str2;
            format = qf6.a0(null, null, 2131754025, objArr);
        } else if (TextUtils.isEmpty(pagerelatedarticle.author)) {
            format = pagerelatedarticle.published_date != 0 ? qf6.D0().h0().format(pagerelatedarticle.published_date * 1000) : !TextUtils.isEmpty(pagerelatedarticle.description) ? pagerelatedarticle.description : pagerelatedarticle.url;
        } else {
            Object[] objArr2 = new Object[i5];
            objArr2[0] = pagerelatedarticle.author;
            format = qf6.a0(null, null, 2131754041, objArr2);
        }
        ow n = o.n(this.a, this, format, null, i4, this.x + i9, this.n, ((qxVar == null || !qxVar.H) && i7 == 0) ? Layout.Alignment.ALIGN_NORMAL : g6b.a(), i11, this.b);
        this.d = n;
        if (n != null) {
            int height = n.d.getHeight() + M5;
            if (this.c != null) {
                height = ep9.v(f, M, height);
            }
            M5 = height;
            ow owVar3 = this.d;
            owVar3.s = i8;
            owVar3.w = i9 + this.x;
        }
        setMeasuredDimension(size, Math.max(i3, M5) + (this.e ? 1 : 0));
    }
}
