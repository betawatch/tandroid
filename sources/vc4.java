// default package

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.text.TextUtils;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.OvershootInterpolator;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class vc4 extends FrameLayout implements ax7, rle {
    public boolean H;
    public Long I;
    public boolean J;
    public Drawable K;
    public boolean a;
    public final int b;
    public final TextView c;
    public final TextView d;
    public final cg0 e;
    public final d69 f;
    public final TextView h;
    public final uu8 n;
    public AnimatorSet r;
    public juc s;
    public boolean w;
    public boolean x;
    public boolean y;

    public vc4(Context context, ule uleVar) {
        super(context);
        int i;
        float f;
        int i2;
        float f2;
        this.a = yle.I.o();
        this.b = t9f.w0;
        TextView textView = new TextView(context);
        this.c = textView;
        ane.X(textView, yle.A6, null);
        nu8.x(textView, 1, 16.0f, 1, 1);
        textView.setSingleLine(true);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        byte b = 5;
        textView.setGravity(fj6.a0 ? 5 : 3);
        boolean z = fj6.a0;
        if (z) {
            i = 5;
            f = 22.0f;
        } else {
            i = 3;
            f = 71.0f;
        }
        addView(textView, euh.d(-2, -2.0f, i, f, 10.0f, z ? 71.0f : 22.0f, 0.0f));
        TextView textView2 = new TextView(context);
        this.d = textView2;
        ane.X(textView2, yle.t6, null);
        nu8.x(textView2, 1, 13.0f, 1, 1);
        textView2.setSingleLine(true);
        textView2.setEllipsize(truncateAt);
        textView2.setGravity(fj6.a0 ? 5 : 3);
        boolean z2 = fj6.a0;
        if (z2) {
            f2 = 100.0f;
            i2 = 5;
        } else {
            i2 = 3;
            f2 = 71.0f;
        }
        addView(textView2, euh.d(-2, -2.0f, i2, f2, 35.0f, z2 ? 71.0f : 100.0f, 0.0f));
        cg0 cg0Var = new cg0(context);
        this.e = cg0Var;
        cg0Var.setAspectFit(true);
        cg0Var.setLayerNum(1);
        boolean z3 = fj6.a0;
        addView(cg0Var, euh.d(48, 48.0f, (z3 ? 5 : 3) | 48, z3 ? 0.0f : 12.0f, 8.0f, z3 ? 12.0f : 0.0f, 0.0f));
        d69 d69Var = new d69(context);
        this.f = d69Var;
        d69Var.setText(fj6.M0(2131754479, null));
        ane.X(d69Var, yle.Bi, null);
        addView(d69Var, euh.i(-2.0f, 28.0f, 8388661, 0.0f, 18.0f, 14.0f, 0.0f));
        TextView textView3 = new TextView(context);
        this.h = textView3;
        textView3.setGravity(17);
        sh4.w(textView3, yle.Ai, null, 1, 14.0f);
        textView3.setText(fj6.M0(2131744275, null));
        addView(textView3, euh.i(-2.0f, 28.0f, 8388661, 0.0f, 16.0f, 14.0f, 0.0f));
        uu8 uu8Var = new uu8(nm.M(4.0f), uleVar, context, false);
        this.n = uu8Var;
        uu8Var.setIcon(R.raw.unlock_icon);
        uu8Var.b(fj6.M0(2131743291, null), new z20(this, b), false);
        uu8Var.setVisibility(8);
        try {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) uu8Var.getIconView().getLayoutParams();
            marginLayoutParams.leftMargin = nm.M(1.0f);
            marginLayoutParams.topMargin = nm.M(1.0f);
            int M = nm.M(20.0f);
            marginLayoutParams.height = M;
            marginLayoutParams.width = M;
            ((ViewGroup.MarginLayoutParams) uu8Var.getTextView().getLayoutParams()).leftMargin = nm.M(3.0f);
            uu8Var.getChildAt(0).setPadding(nm.M(8.0f), 0, nm.M(8.0f), 0);
        } catch (Exception unused) {
        }
        addView(this.n, euh.i(-2.0f, 28.0f, 8388661, 0.0f, 16.0f, 10.0f, 0.0f));
        updateColors();
    }

    public final void a(juc jucVar, boolean z, boolean z2, boolean z3) {
        TLRPC.Document document;
        TLRPC.Document document2;
        juc jucVar2;
        TLRPC.StickerSet stickerSet;
        ArrayList<TLRPC.Document> arrayList;
        AnimatorSet animatorSet = this.r;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.r = null;
        }
        this.y = z;
        this.s = jucVar;
        setWillNotDraw(!z);
        String str = this.s.set.title;
        TextView textView = this.c;
        textView.setText(str);
        textView.setCompoundDrawablesWithIntrinsicBounds(0, 0, 0, 0);
        TLRPC.StickerSet stickerSet2 = jucVar.set;
        this.d.setText(fj6.G(stickerSet2.count, stickerSet2.emojis ? "EmojiCount" : "Stickers", new Object[0]));
        boolean z4 = jucVar instanceof nuc;
        int i = this.b;
        if (!z4 || (stickerSet = jucVar.set) == null) {
            document = jucVar.cover;
            if (document == null) {
                if (jucVar.covers.isEmpty()) {
                    if (jucVar instanceof luc) {
                        luc lucVar = (luc) jucVar;
                        if (!lucVar.documents.isEmpty()) {
                            ArrayList<TLRPC.Document> arrayList2 = lucVar.documents;
                            document = arrayList2.get(0);
                            for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                                if (arrayList2.get(i2).id == jucVar.set.thumb_document_id) {
                                    document2 = arrayList2.get(i2);
                                    document = document2;
                                    break;
                                }
                            }
                        }
                    }
                    document = null;
                } else {
                    document = jucVar.covers.get(0);
                    if (jucVar.set != null) {
                        for (int i3 = 0; i3 < jucVar.covers.size(); i3++) {
                            if (jucVar.covers.get(i3).id == jucVar.set.thumb_document_id) {
                                document2 = jucVar.covers.get(i3);
                                document = document2;
                                break;
                            }
                        }
                    }
                }
            }
        } else {
            this.I = Long.valueOf(stickerSet.id);
            if (!this.H) {
                ex7.f(i).b(this, ex7.D0);
                this.H = true;
            }
            TLRPC.TL_messages_stickerSet n0 = zz6.e0(i).n0(zz6.c0(jucVar.set), Integer.valueOf(jucVar.set.hash), false, false, null);
            if (n0 != null && (arrayList = n0.documents) != null && !arrayList.isEmpty()) {
                document = n0.documents.get(0);
                int i4 = 0;
                while (true) {
                    if (i4 >= n0.documents.size()) {
                        break;
                    }
                    if (n0.documents.get(i4).id == jucVar.set.thumb_document_id) {
                        document = n0.documents.get(i4);
                        break;
                    }
                    i4++;
                }
            }
            document = null;
        }
        cg0 cg0Var = this.e;
        if (document != null) {
            if (dc7.p(document)) {
                TLObject y = pg4.y(jucVar.set.thumbs, 90, false, null, false);
                if (y == null) {
                    y = document;
                }
                tqb d = bt3.d(jucVar.set.thumbs, yle.U6, 1.0f, false);
                boolean z5 = y instanceof TLRPC.Document;
                au5 c = z5 ? au5.c(pg4.y(document.thumbs, 90, false, null, false), document) : au5.k((TLRPC.PhotoSize) y, document, jucVar.set.thumb_version);
                if (z5 && (dc7.W2(document, true) || dc7.b5(document))) {
                    if (d != null) {
                        cg0Var.q(au5.b(document), "50_50", d, jucVar);
                    } else {
                        cg0Var.i(au5.b(document), "50_50", c, null, 0, jucVar);
                    }
                } else if (c == null || c.p != 1) {
                    cg0Var.o(c, "50_50", "webp", d, jucVar);
                } else {
                    cg0Var.o(c, "50_50", "tgs", d, jucVar);
                }
            } else {
                TLRPC.PhotoSize y2 = pg4.y(document.thumbs, 90, false, null, false);
                if (y2 != null) {
                    cg0Var.o(au5.c(y2, document), "50_50", "webp", null, jucVar);
                } else {
                    cg0Var.o(au5.b(document), "50_50", "webp", null, jucVar);
                }
            }
            jucVar2 = jucVar;
        } else {
            jucVar2 = jucVar;
            cg0Var.o(null, null, "webp", null, jucVar2);
        }
        d69 d69Var = this.f;
        d69Var.setVisibility(0);
        this.J = z2;
        this.w = z2 || zz6.e0(i).E0(jucVar2.set.id, true);
        boolean z6 = !t9f.h(i).p() && dc7.h4(jucVar2);
        this.x = z6;
        uu8 uu8Var = this.n;
        TextView textView2 = this.h;
        if (z3) {
            if (z6) {
                uu8Var.setVisibility(0);
                textView2.setVisibility(0);
                d69Var.setVisibility(0);
            } else {
                uu8Var.setVisibility(0);
                if (this.w) {
                    textView2.setVisibility(0);
                } else {
                    d69Var.setVisibility(0);
                }
            }
            AnimatorSet animatorSet2 = new AnimatorSet();
            this.r = animatorSet2;
            animatorSet2.setDuration(250L);
            AnimatorSet animatorSet3 = this.r;
            float[] fArr = {(!this.w || this.x) ? 0.0f : 1.0f};
            Property property = View.ALPHA;
            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(textView2, (Property<TextView, Float>) property, fArr);
            float[] fArr2 = {(!this.w || this.x) ? 0.0f : 1.0f};
            Property property2 = View.SCALE_X;
            ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(textView2, (Property<TextView, Float>) property2, fArr2);
            float[] fArr3 = {(!this.w || this.x) ? 0.0f : 1.0f};
            Property property3 = View.SCALE_Y;
            animatorSet3.playTogether(ofFloat, ofFloat2, ObjectAnimator.ofFloat(textView2, (Property<TextView, Float>) property3, fArr3), ObjectAnimator.ofFloat(d69Var, (Property<d69, Float>) property, (this.w || this.x) ? 0.0f : 1.0f), ObjectAnimator.ofFloat(d69Var, (Property<d69, Float>) property2, (this.w || this.x) ? 0.0f : 1.0f), ObjectAnimator.ofFloat(uu8Var, (Property<uu8, Float>) property3, !this.x ? 0.0f : 1.0f), ObjectAnimator.ofFloat(uu8Var, (Property<uu8, Float>) property2, !this.x ? 0.0f : 1.0f), ObjectAnimator.ofFloat(uu8Var, (Property<uu8, Float>) property3, !this.x ? 0.0f : 1.0f));
            this.r.addListener(new dh2(this, (byte) 24));
            this.r.setInterpolator(new OvershootInterpolator(1.02f));
            this.r.start();
            return;
        }
        if (z6) {
            uu8Var.setVisibility(0);
            uu8Var.setAlpha(1.0f);
            uu8Var.setScaleX(1.0f);
            uu8Var.setScaleY(1.0f);
            d69Var.setVisibility(4);
            d69Var.setAlpha(0.0f);
            d69Var.setScaleX(0.0f);
            d69Var.setScaleY(0.0f);
            textView2.setVisibility(4);
            textView2.setAlpha(0.0f);
            textView2.setScaleX(0.0f);
            textView2.setScaleY(0.0f);
            return;
        }
        uu8Var.setVisibility(8);
        uu8Var.setAlpha(0.0f);
        uu8Var.setScaleX(0.0f);
        uu8Var.setScaleY(0.0f);
        if (this.w) {
            textView2.setVisibility(0);
            textView2.setAlpha(1.0f);
            textView2.setScaleX(1.0f);
            textView2.setScaleY(1.0f);
            d69Var.setVisibility(4);
            d69Var.setAlpha(0.0f);
            d69Var.setScaleX(0.0f);
            d69Var.setScaleY(0.0f);
            return;
        }
        d69Var.setVisibility(0);
        d69Var.setAlpha(1.0f);
        d69Var.setScaleX(1.0f);
        d69Var.setScaleY(1.0f);
        textView2.setVisibility(4);
        textView2.setAlpha(0.0f);
        textView2.setScaleX(0.0f);
        textView2.setScaleY(0.0f);
    }

    @Override // rle
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(yle.wi));
        hashSet.add(Integer.valueOf(yle.xi));
        hashSet.add(Integer.valueOf(yle.X6));
    }

    @Override // ax7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ex7.D0) {
            long longValue = ((Long) objArr[0]).longValue();
            Long l = this.I;
            if (l == null || l.longValue() != longValue) {
                return;
            }
            this.I = null;
            nuc nucVar = new nuc();
            nucVar.set = ((TLRPC.TL_messages_stickerSet) objArr[1]).set;
            a(nucVar, this.y, this.J, true);
        }
    }

    public cg0 getImageView() {
        return this.e;
    }

    public juc getStickerSet() {
        return this.s;
    }

    public TextView getTextView() {
        return this.c;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (this.H) {
            ex7.f(this.b).n(this, ex7.D0);
            this.H = false;
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        if (this.y) {
            canvas.drawLine(fj6.a0 ? 0.0f : nm.M(71.0f), getHeight() - 1, getWidth() - (fj6.a0 ? nm.M(71.0f) : 0), getHeight() - 1, yle.h0);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(nm.M(64.0f) + (this.y ? 1 : 0), TLObject.FLAG_30));
        int measuredWidth = this.f.getMeasuredWidth();
        TextView textView = this.h;
        int measuredWidth2 = textView.getMeasuredWidth();
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) textView.getLayoutParams();
        if (measuredWidth2 < measuredWidth) {
            layoutParams.rightMargin = nu8.h(measuredWidth, measuredWidth2, 2, nm.M(14.0f));
        } else {
            layoutParams.rightMargin = nm.M(14.0f);
        }
        measureChildWithMargins(this.c, i, measuredWidth, i2, 0);
    }

    public void setAddOnClickListener(View.OnClickListener onClickListener) {
        this.f.setOnClickListener(onClickListener);
        this.h.setOnClickListener(onClickListener);
    }

    @Override // rle
    public final void updateColors() {
        d69 d69Var = this.f;
        if (d69Var != null) {
            d69Var.setProgressColor(yle.v0(null, yle.wi, false));
            try {
                Drawable background = d69Var.getBackground();
                if (background != null && background == this.K && (background instanceof RippleDrawable)) {
                    RippleDrawable rippleDrawable = (RippleDrawable) background;
                    if (rippleDrawable.getNumberOfLayers() > 0 && rippleDrawable.getId(0) != 16908334 && (rippleDrawable.getDrawable(0) instanceof ShapeDrawable)) {
                        int v0 = yle.v0(null, yle.xi, false);
                        ShapeDrawable shapeDrawable = (ShapeDrawable) rippleDrawable.getDrawable(0);
                        if (shapeDrawable.getPaint().getColor() == v0 && this.a == yle.I.o()) {
                            return;
                        }
                        this.a = yle.I.o();
                        shapeDrawable.getPaint().setColor(v0);
                        rippleDrawable.setColor(ColorStateList.valueOf(qle.b(v0)));
                        rippleDrawable.invalidateSelf();
                        return;
                    }
                }
            } catch (Exception e) {
                ug4.g(e, true);
            }
            int v02 = yle.v0(null, yle.xi, false);
            yle.v0(null, yle.zi, false);
            d69Var.setBackground(qle.e(v02, 14.0f));
            this.K = d69Var.getBackground();
        }
    }
}
