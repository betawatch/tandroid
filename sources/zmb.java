// default package

import android.animation.AnimatorSet;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class zmb extends FrameLayout implements hrd {
    public final TextView H;
    public final TextView I;
    public final n19 J;
    public final ImageView K;
    public AnimatorSet L;
    public final byte a;
    public final qi9 b;
    public final TextView c;
    public final vg0 d;
    public final wk2 e;
    public boolean f;
    public final ImageView h;
    public final ImageView n;
    public TLRPC.TL_messages_stickerSet r;
    public boolean s;
    public final Rect w;
    public boolean x;
    public final FrameLayout y;

    /* JADX WARN: Multi-variable type inference failed */
    public zmb(Context context, int i) {
        super(context);
        this.w = new Rect();
        this.a = i;
        vg0 vg0Var = new vg0(context);
        this.d = vg0Var;
        vg0Var.setAspectFit(true);
        vg0Var.setLayerNum(1);
        boolean z = qo6.a0;
        addView(vg0Var, tzg.d(40, 40.0f, (z ? 5 : 3) | 48, z ? 0.0f : 13.0f, 9.0f, z ? 13.0f : 0.0f, 0.0f));
        if (i != 0) {
            ImageView imageView = new ImageView(context);
            this.h = imageView;
            imageView.setFocusable(false);
            ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
            imageView.setScaleType(scaleType);
            if (i != 3) {
                int i2 = ord.Ei;
                e4a d0 = ord.d0(ord.v0(null, i2, false), 1, -1);
                msd M = qsd.M(i2);
                imageView.setBackground(d0);
                qsd.j(imageView, d0, null, M, null);
            }
            if (i == 1) {
                int i3 = ord.Di;
                PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                qsd.s(imageView, i3, null, mode);
                imageView.setImageResource(R.drawable.msg_actions);
                imageView.setContentDescription(qo6.M0(2131754834, null));
                addView(imageView, tzg.e(40, 40, (qo6.a0 ? 3 : 5) | 16));
                ImageView imageView2 = new ImageView(context);
                this.n = imageView2;
                imageView2.setAlpha(0.0f);
                imageView2.setVisibility(8);
                imageView2.setScaleType(scaleType);
                imageView2.setImageResource(R.drawable.list_reorder);
                qsd.s(imageView2, i3, null, mode);
                addView(imageView2, tzg.h(58.0f, 58.0f, 8388613));
                wk2 wk2Var = new wk2(21, null, context);
                this.e = wk2Var;
                wk2Var.b(-1, ord.X5, ord.e7);
                wk2Var.setDrawUnchecked(false);
                wk2Var.setDrawBackgroundAsArc(3);
                addView(wk2Var, tzg.i(24.0f, 24.0f, 8388611, 34.0f, 30.0f, 0.0f, 0.0f));
            } else if (i == 3) {
                qsd.s(imageView, ord.vi, null, PorterDuff.Mode.MULTIPLY);
                imageView.setImageResource(R.drawable.floating_check);
                boolean z2 = qo6.a0;
                addView(imageView, tzg.d(40, 40.0f, (z2 ? 3 : 5) | 48, z2 ? 10 : 0, 9.0f, z2 ? 0 : 10, 0.0f));
            }
        }
        FrameLayout frameLayout = new FrameLayout(getContext());
        this.y = frameLayout;
        TextView textView = new TextView(context);
        this.H = textView;
        textView.setTextSize(1, 14.0f);
        textView.setTypeface(an.o());
        textView.setText(qo6.M0(2131754479, null));
        qsd.X(textView, ord.Bi, null);
        int i4 = ord.xi;
        int v0 = ord.v0(null, i4, false);
        int i5 = ord.zi;
        e4a d = grd.d(v0, ord.v0(null, i5, false), 14.0f);
        msd M2 = qsd.M(i4);
        msd M3 = qsd.M(i5);
        textView.setBackground(d);
        qsd.j(textView, d, M2, M3, null);
        textView.setPadding(an.M(14.0f), 0, an.M(14.0f), 0);
        textView.setGravity(17);
        textView.setOnClickListener(new o30(this, (byte) 16));
        frameLayout.addView(textView, tzg.h(-2.0f, 28.0f, (qo6.a0 ? 3 : 5) | 16));
        m6h.a(textView);
        TextView textView2 = new TextView(context);
        this.I = textView2;
        textView2.setTextSize(1, 14.0f);
        textView2.setTypeface(an.o());
        textView2.setText(qo6.M0(2131744308, null));
        qsd.X(textView2, ord.Ai, null);
        e4a d2 = grd.d(0, ord.v0(null, i4, false) & 452984831, 14.0f);
        msd g = qsd.g(i4, 26);
        textView2.setBackground(d2);
        qsd.j(textView2, d2, null, g, null);
        textView2.setPadding(an.M(12.0f), 0, an.M(12.0f), 0);
        textView2.setGravity(17);
        textView2.setOnClickListener(new o30(this, (byte) 16));
        frameLayout.addView(textView2, tzg.i(-2.0f, 32.0f, (qo6.a0 ? 3 : 5) | 16, 0.0f, -2.0f, 0.0f, 0.0f));
        m6h.a(textView2);
        n19 n19Var = new n19(an.M(4.0f), null, context, false);
        this.J = n19Var;
        n19Var.setIcon(R.raw.unlock_icon);
        n19Var.b(qo6.M0(2131743325, null), new o30(this, (byte) 16), false);
        try {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) n19Var.getIconView().getLayoutParams();
            marginLayoutParams.leftMargin = an.M(1.0f);
            marginLayoutParams.topMargin = an.M(1.0f);
            int M4 = an.M(20.0f);
            marginLayoutParams.height = M4;
            marginLayoutParams.width = M4;
            ((ViewGroup.MarginLayoutParams) n19Var.getTextView().getLayoutParams()).leftMargin = an.M(3.0f);
            n19Var.getChildAt(0).setPadding(an.M(8.0f), 0, an.M(8.0f), 0);
        } catch (Exception unused) {
        }
        this.y.addView(this.J, tzg.h(-2.0f, 28.0f, (qo6.a0 ? 3 : 5) | 16));
        m6h.a(this.J);
        this.y.setPadding(an.M(10.0f), 0, an.M(10.0f), 0);
        addView(this.y, tzg.d(-2, -1.0f, qo6.a0 ? 3 : 5, 0.0f, 0.0f, 0.0f, 0.0f));
        this.y.setOnClickListener(new nta(this, (byte) 18));
        qi9 qi9Var = new qi9(context, (byte) 4);
        this.b = qi9Var;
        e38.i(qi9Var);
        qsd.X(qi9Var, ord.A6, null);
        qi9Var.setTextSize(1, 16.0f);
        qi9Var.setTypeface(an.o());
        qi9Var.setLines(1);
        qi9Var.setMaxLines(1);
        qi9Var.setSingleLine(true);
        qi9Var.setEllipsize(TextUtils.TruncateAt.END);
        qi9Var.setGravity(tzg.y());
        addView(qi9Var, tzg.i(-2.0f, -2.0f, 8388611, 71.0f, 9.0f, 70.0f, 0.0f));
        TextView textView3 = new TextView(context);
        this.c = textView3;
        qsd.X(textView3, ord.t6, null);
        g19.x(textView3, 1, 13.0f, 1, 1);
        textView3.setSingleLine(true);
        textView3.setGravity(tzg.y());
        addView(textView3, tzg.i(-2.0f, -2.0f, 8388611, 71.0f, 32.0f, 70.0f, 0.0f));
        if (i == 3) {
            ImageView imageView3 = new ImageView(context);
            this.K = imageView3;
            imageView3.setImageResource(R.drawable.msg_close);
            imageView3.setPadding(an.M(8.0f), an.M(8.0f), an.M(8.0f), an.M(8.0f));
            qsd.s(imageView3, ord.s6, null, PorterDuff.Mode.SRC_IN);
            int i6 = ord.c6;
            e4a d02 = ord.d0(ord.v0(null, i6, false), 1, -1);
            msd M5 = qsd.M(i6);
            imageView3.setBackground(d02);
            qsd.j(imageView3, d02, null, M5, null);
            imageView3.setVisibility(8);
            boolean z3 = qo6.a0;
            addView(imageView3, tzg.d(-2, -2.0f, (z3 ? 3 : 5) | 16, z3 ? 4.0f : 0.0f, 0.0f, z3 ? 0.0f : 4.0f, 0.0f));
        }
        e(0);
    }

    public final boolean a() {
        byte b = this.a;
        if (b == 1) {
            return this.e.a.q;
        }
        if (b == 3) {
            if (this.h.getVisibility() != 0) {
                return false;
            }
        } else if (!this.x || this.y.getVisibility() != 0) {
            return false;
        }
        return true;
    }

    @Override // hrd
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(ord.g6));
    }

    public final void b(boolean z, boolean z2) {
        byte b = this.a;
        if (b == 1) {
            this.e.a(z, z2);
            return;
        }
        if (b == 3) {
            ImageView imageView = this.h;
            if (z2) {
                imageView.animate().cancel();
                imageView.animate().setListener(new xmb(this, z, (byte) 0)).alpha(z ? 1.0f : 0.0f).scaleX(z ? 1.0f : 0.1f).scaleY(z ? 1.0f : 0.1f).setDuration(150L).start();
                return;
            }
            imageView.setVisibility(z ? 0 : 4);
            if (z) {
                imageView.setAlpha(1.0f);
                imageView.setScaleX(1.0f);
                imageView.setScaleY(1.0f);
                return;
            } else {
                imageView.setAlpha(0.0f);
                imageView.setScaleX(0.1f);
                imageView.setScaleY(0.1f);
                return;
            }
        }
        if (this.x) {
            FrameLayout frameLayout = this.y;
            if (z2) {
                frameLayout.animate().cancel();
                frameLayout.animate().setListener(new xmb(this, z, (byte) 1)).alpha(z ? 1.0f : 0.0f).scaleX(z ? 1.0f : 0.1f).scaleY(z ? 1.0f : 0.1f).setDuration(150L).start();
                return;
            }
            frameLayout.setVisibility(z ? 0 : 4);
            if (z) {
                frameLayout.setAlpha(1.0f);
                frameLayout.setScaleX(1.0f);
                frameLayout.setScaleY(1.0f);
            } else {
                frameLayout.setAlpha(0.0f);
                frameLayout.setScaleX(0.1f);
                frameLayout.setScaleY(0.1f);
            }
        }
    }

    public final void c(final boolean z) {
        float f;
        final byte b = 1;
        if (this.a == 1) {
            float f2 = 0.0f;
            float f3 = 1.0f;
            if (z) {
                f = 1.0f;
            } else {
                f = 0.0f;
                f2 = 1.0f;
            }
            final byte b2 = 2;
            final byte b3 = 0;
            float[] fArr = {f, f2};
            float f4 = 0.66f;
            if (z) {
                f3 = 0.66f;
                f4 = 1.0f;
            }
            float[] fArr2 = {f4, f3};
            ImageView imageView = this.n;
            imageView.setVisibility(0);
            ViewPropertyAnimator duration = imageView.animate().alpha(fArr[0]).scaleX(fArr2[0]).scaleY(fArr2[0]).setDuration(200L);
            d93 d93Var = tz3.a;
            duration.setInterpolator(d93Var).withEndAction(new Runnable(this) { // from class: wmb
                public final /* synthetic */ zmb b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b4 = b3;
                    boolean z2 = z;
                    zmb zmbVar = this.b;
                    switch (b4) {
                        case 0:
                            if (!z2) {
                                zmbVar.n.setVisibility(8);
                                break;
                            }
                            break;
                        case 1:
                            if (z2) {
                                zmbVar.y.setVisibility(8);
                                break;
                            }
                            break;
                        default:
                            if (z2) {
                                zmbVar.h.setVisibility(8);
                                break;
                            }
                            break;
                    }
                }
            }).start();
            if (this.x) {
                FrameLayout frameLayout = this.y;
                frameLayout.setVisibility(0);
                frameLayout.animate().alpha(fArr[1]).scaleX(fArr2[1]).scaleY(fArr2[1]).setDuration(200L).setInterpolator(d93Var).withEndAction(new Runnable(this) { // from class: wmb
                    public final /* synthetic */ zmb b;

                    {
                        this.b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b4 = b;
                        boolean z2 = z;
                        zmb zmbVar = this.b;
                        switch (b4) {
                            case 0:
                                if (!z2) {
                                    zmbVar.n.setVisibility(8);
                                    break;
                                }
                                break;
                            case 1:
                                if (z2) {
                                    zmbVar.y.setVisibility(8);
                                    break;
                                }
                                break;
                            default:
                                if (z2) {
                                    zmbVar.h.setVisibility(8);
                                    break;
                                }
                                break;
                        }
                    }
                }).start();
            } else {
                ImageView imageView2 = this.h;
                imageView2.setVisibility(0);
                imageView2.animate().alpha(fArr[1]).scaleX(fArr2[1]).scaleY(fArr2[1]).setDuration(200L).setInterpolator(d93Var).withEndAction(new Runnable(this) { // from class: wmb
                    public final /* synthetic */ zmb b;

                    {
                        this.b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b4 = b2;
                        boolean z2 = z;
                        zmb zmbVar = this.b;
                        switch (b4) {
                            case 0:
                                if (!z2) {
                                    zmbVar.n.setVisibility(8);
                                    break;
                                }
                                break;
                            case 1:
                                if (z2) {
                                    zmbVar.y.setVisibility(8);
                                    break;
                                }
                                break;
                            default:
                                if (z2) {
                                    zmbVar.h.setVisibility(8);
                                    break;
                                }
                                break;
                        }
                    }
                }).start();
            }
        }
    }

    public final void d(TLRPC.TL_messages_stickerSet tL_messages_stickerSet, boolean z, boolean z2) {
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet2;
        TLRPC.Document document;
        this.f = z;
        this.r = tL_messages_stickerSet;
        this.s = z2;
        vg0 vg0Var = this.d;
        vg0Var.setVisibility(0);
        qi9 qi9Var = this.b;
        qi9Var.setTranslationY(0.0f);
        qi9Var.setText(this.r.set.title);
        boolean z3 = this.r.set.archived;
        TextView textView = this.c;
        if (z3) {
            qi9Var.setAlpha(0.5f);
            textView.setAlpha(0.5f);
            vg0Var.setAlpha(0.5f);
        } else {
            qi9Var.setAlpha(1.0f);
            textView.setAlpha(1.0f);
            vg0Var.setAlpha(1.0f);
        }
        boolean z4 = tL_messages_stickerSet.set.emojis;
        this.x = z4;
        this.y.setVisibility(z4 ? 0 : 8);
        this.h.setVisibility(this.x ? 8 : 0);
        vg0Var.setColorFilter(null);
        ArrayList<TLRPC.Document> arrayList = tL_messages_stickerSet.documents;
        if (arrayList == null || arrayList.isEmpty()) {
            tL_messages_stickerSet2 = tL_messages_stickerSet;
            textView.setText(qo6.G(0, tL_messages_stickerSet2.set.emojis ? "EmojiCount" : "Stickers", new Object[0]));
            vg0Var.setImageDrawable(null);
            if (tL_messages_stickerSet2.set.thumb_document_id != 0) {
                pn.g(mfe.w0).b(tL_messages_stickerSet2.set.thumb_document_id, new lh7(this, (byte) 2));
            }
        } else {
            textView.setText(qo6.G(arrayList.size(), this.x ? "EmojiCount" : "Stickers", new Object[0]));
            int i = 0;
            while (true) {
                if (i >= arrayList.size()) {
                    document = null;
                    break;
                }
                document = arrayList.get(i);
                if (document != null && document.id == tL_messages_stickerSet.set.thumb_document_id) {
                    break;
                } else {
                    i++;
                }
            }
            if (document == null) {
                document = arrayList.get(0);
            }
            TLRPC.Document document2 = document;
            il6.e(1);
            TLObject y = hk4.y(tL_messages_stickerSet.set.thumbs, 90, false, null, false);
            if (y == null) {
                y = document2;
            }
            j0c d = bw3.d(tL_messages_stickerSet.set.thumbs, ord.U6, 1.0f, false);
            boolean z5 = y instanceof TLRPC.Document;
            oz5 c = z5 ? oz5.c(hk4.y(document2.thumbs, 90, false, null, false), document2) : oz5.k((TLRPC.PhotoSize) y, document2, tL_messages_stickerSet.set.thumb_version);
            String concat = "50_50".concat(!il6.e(this.x ? 16388 : 1) ? "_firstframe" : "");
            if (z5 && (vh7.U2(document2, true) || vh7.Z4(document2))) {
                if (d != null) {
                    vg0Var.q(oz5.b(document2), concat, d, tL_messages_stickerSet);
                    tL_messages_stickerSet2 = tL_messages_stickerSet;
                } else {
                    vg0Var.j(oz5.b(document2), concat, c, null, 0, tL_messages_stickerSet);
                    tL_messages_stickerSet2 = tL_messages_stickerSet;
                }
                if (vh7.N4(document2)) {
                    vg0Var.setColorFilter(ord.p3);
                }
            } else {
                tL_messages_stickerSet2 = tL_messages_stickerSet;
                if (c == null || c.p != 1) {
                    vg0Var.o(c, concat, "webp", d, tL_messages_stickerSet2);
                } else {
                    vg0Var.o(c, concat, "tgs", d, tL_messages_stickerSet2);
                }
            }
        }
        if (this.s) {
            textView.setText((tL_messages_stickerSet2.set.emojis ? "t.me/addemoji/" : "t.me/addstickers/") + tL_messages_stickerSet2.set.short_name);
        }
    }

    public final void e(int i) {
        AnimatorSet animatorSet = this.L;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.L = null;
        }
        byte b = 16;
        n19 n19Var = this.J;
        if (i == 1) {
            n19Var.b(qo6.M0(2131743325, null), new o30(this, b), false);
        } else if (i == 2) {
            n19Var.b(qo6.M0(2131745643, null), new o30(this, b), false);
        }
        n19Var.setEnabled(i == 1 || i == 2);
        boolean z = i == 3;
        TextView textView = this.H;
        textView.setEnabled(z);
        boolean z2 = i == 4;
        TextView textView2 = this.I;
        textView2.setEnabled(z2);
        n19Var.setAlpha((i == 1 || i == 2) ? 1.0f : 0.0f);
        n19Var.setScaleX((i == 1 || i == 2) ? 1.0f : 0.6f);
        n19Var.setScaleY((i == 1 || i == 2) ? 1.0f : 0.6f);
        n19Var.setVisibility((i == 1 || i == 2) ? 0 : 8);
        textView.setAlpha(i == 3 ? 1.0f : 0.0f);
        textView.setScaleX(i == 3 ? 1.0f : 0.6f);
        textView.setScaleY(i == 3 ? 1.0f : 0.6f);
        textView.setVisibility(i == 3 ? 0 : 8);
        textView2.setAlpha(i == 4 ? 1.0f : 0.0f);
        textView2.setScaleX(i == 4 ? 1.0f : 0.6f);
        textView2.setScaleY(i != 4 ? 0.6f : 1.0f);
        textView2.setVisibility(i != 4 ? 8 : 0);
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(an.M(58.0f), TLObject.FLAG_30);
        FrameLayout frameLayout = this.y;
        frameLayout.measure(-2146483649, makeMeasureSpec);
        int measuredWidth = frameLayout.getMeasuredWidth() + an.M(26.0f);
        boolean z3 = qo6.a0;
        TextView textView3 = this.c;
        qi9 qi9Var = this.b;
        if (z3) {
            ((ViewGroup.MarginLayoutParams) qi9Var.getLayoutParams()).leftMargin = measuredWidth;
            ((ViewGroup.MarginLayoutParams) textView3.getLayoutParams()).leftMargin = measuredWidth;
        } else {
            ((ViewGroup.MarginLayoutParams) qi9Var.getLayoutParams()).rightMargin = measuredWidth;
            ((ViewGroup.MarginLayoutParams) textView3.getLayoutParams()).rightMargin = measuredWidth;
        }
    }

    public TLRPC.TL_messages_stickerSet getStickersSet() {
        return this.r;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        if (this.f) {
            canvas.drawLine(qo6.a0 ? 0.0f : an.M(71.0f), getHeight() - 1, (getWidth() - getPaddingRight()) - (qo6.a0 ? an.M(71.0f) : 0), getHeight() - 1, ord.h0);
        }
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        wk2 wk2Var = this.e;
        if (wk2Var == null || !wk2Var.a.q) {
            return;
        }
        accessibilityNodeInfo.setCheckable(true);
        accessibilityNodeInfo.setChecked(true);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(an.M(58.0f) + (this.f ? 1 : 0), TLObject.FLAG_30));
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        FrameLayout frameLayout;
        ImageView imageView;
        Drawable background = getBackground();
        Rect rect = this.w;
        if (background != null && (imageView = this.h) != null) {
            imageView.getHitRect(rect);
            if (rect.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                return true;
            }
        }
        if (getBackground() != null && this.x && (frameLayout = this.y) != null) {
            frameLayout.getHitRect(rect);
            if (rect.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                return true;
            }
        }
        return super.onTouchEvent(motionEvent);
    }

    public void setChecked(boolean z) {
        b(z, true);
    }

    public void setDeleteAction(View.OnClickListener onClickListener) {
        ImageView imageView = this.K;
        if (imageView != null) {
            imageView.setVisibility(onClickListener == null ? 8 : 0);
            imageView.setOnClickListener(onClickListener);
        }
    }

    public void setNeedDivider(boolean z) {
        this.f = z;
    }

    public void setOnOptionsClick(View.OnClickListener onClickListener) {
        ImageView imageView = this.h;
        if (imageView == null) {
            return;
        }
        imageView.setOnClickListener(onClickListener);
    }

    public void setOnReorderButtonTouchListener(View.OnTouchListener onTouchListener) {
        this.n.setOnTouchListener(onTouchListener);
    }

    public void setReorderable(boolean z) {
        c(z);
    }

    @Override // hrd
    public final void updateColors() {
    }
}
