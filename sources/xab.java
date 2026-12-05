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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class xab extends FrameLayout implements evb {
    public final TextView E;
    public final TextView F;
    public final dr8 G;
    public final ImageView H;
    public AnimatorSet I;
    public final byte a;
    public final v79 b;
    public final TextView c;
    public final bf0 d;
    public final di2 e;
    public boolean f;
    public final ImageView h;
    public final ImageView n;
    public TLRPC.TL_messages_stickerSet r;
    public boolean s;
    public final Rect w;
    public boolean x;
    public final FrameLayout y;

    /* JADX WARN: Multi-variable type inference failed */
    public xab(Context context, int i) {
        super(context);
        this.w = new Rect();
        this.a = i;
        bf0 bf0Var = new bf0(context);
        this.d = bf0Var;
        bf0Var.setAspectFit(true);
        bf0Var.setLayerNum(1);
        boolean z = ag6.a0;
        addView(bf0Var, j0f.d(40, 40.0f, (z ? 5 : 3) | 48, z ? 0.0f : 13.0f, 9.0f, z ? 13.0f : 0.0f, 0.0f));
        if (i != 0) {
            ImageView imageView = new ImageView(context);
            this.h = imageView;
            imageView.setFocusable(false);
            ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
            imageView.setScaleType(scaleType);
            if (i != 3) {
                int i2 = lvb.Mi;
                fg0 f0 = lvb.f0(lvb.w0(null, i2, false), 1, -1);
                fwb M = jwb.M(i2);
                imageView.setBackground(f0);
                jwb.j(imageView, f0, null, M, null);
            }
            if (i == 1) {
                int i3 = lvb.Li;
                PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                jwb.s(imageView, i3, null, mode);
                imageView.setImageResource(R.drawable.msg_actions);
                imageView.setContentDescription(ag6.M0(2131754834, null));
                addView(imageView, j0f.e(40, 40, (ag6.a0 ? 3 : 5) | 16));
                ImageView imageView2 = new ImageView(context);
                this.n = imageView2;
                imageView2.setAlpha(0.0f);
                imageView2.setVisibility(8);
                imageView2.setScaleType(scaleType);
                imageView2.setImageResource(R.drawable.list_reorder);
                jwb.s(imageView2, i3, null, mode);
                addView(imageView2, j0f.h(58.0f, 58.0f, 8388613));
                di2 di2Var = new di2(21, null, context);
                this.e = di2Var;
                di2Var.b(-1, lvb.d6, lvb.k7);
                di2Var.setDrawUnchecked(false);
                di2Var.setDrawBackgroundAsArc(3);
                addView(di2Var, j0f.i(24.0f, 24.0f, 8388611, 34.0f, 30.0f, 0.0f, 0.0f));
            } else if (i == 3) {
                jwb.s(imageView, lvb.Di, null, PorterDuff.Mode.MULTIPLY);
                imageView.setImageResource(R.drawable.floating_check);
                boolean z2 = ag6.a0;
                addView(imageView, j0f.d(40, 40.0f, (z2 ? 3 : 5) | 48, z2 ? 10 : 0, 9.0f, z2 ? 0 : 10, 0.0f));
            }
        }
        FrameLayout frameLayout = new FrameLayout(getContext());
        this.y = frameLayout;
        TextView textView = new TextView(context);
        this.E = textView;
        textView.setTextSize(1, 14.0f);
        textView.setTypeface(pl.o());
        textView.setText(ag6.M0(2131754479, null));
        jwb.X(textView, lvb.Ji, null);
        int i4 = lvb.Fi;
        int w0 = lvb.w0(null, i4, false);
        int i5 = lvb.Hi;
        fg0 d = dvb.d(w0, lvb.w0(null, i5, false), 14.0f);
        fwb M2 = jwb.M(i4);
        fwb M3 = jwb.M(i5);
        textView.setBackground(d);
        jwb.j(textView, d, M2, M3, null);
        textView.setPadding(pl.M(14.0f), 0, pl.M(14.0f), 0);
        textView.setGravity(17);
        byte b = 15;
        textView.setOnClickListener(new w10(this, b));
        frameLayout.addView(textView, j0f.h(-2.0f, 28.0f, (ag6.a0 ? 3 : 5) | 16));
        x6f.a(textView);
        TextView textView2 = new TextView(context);
        this.F = textView2;
        textView2.setTextSize(1, 14.0f);
        textView2.setTypeface(pl.o());
        textView2.setText(ag6.M0(2131744453, null));
        jwb.X(textView2, lvb.Ii, null);
        fg0 d2 = dvb.d(0, lvb.w0(null, i4, false) & 452984831, 14.0f);
        fwb g = jwb.g(i4, 26);
        textView2.setBackground(d2);
        jwb.j(textView2, d2, null, g, null);
        textView2.setPadding(pl.M(12.0f), 0, pl.M(12.0f), 0);
        textView2.setGravity(17);
        textView2.setOnClickListener(new w10(this, b));
        frameLayout.addView(textView2, j0f.i(-2.0f, 32.0f, (ag6.a0 ? 3 : 5) | 16, 0.0f, -2.0f, 0.0f, 0.0f));
        x6f.a(textView2);
        dr8 dr8Var = new dr8(pl.M(4.0f), null, context, false);
        this.G = dr8Var;
        dr8Var.setIcon(R.raw.unlock_icon);
        dr8Var.b(ag6.M0(2131743472, null), new w10(this, b), false);
        try {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) dr8Var.getIconView().getLayoutParams();
            marginLayoutParams.leftMargin = pl.M(1.0f);
            marginLayoutParams.topMargin = pl.M(1.0f);
            int M4 = pl.M(20.0f);
            marginLayoutParams.height = M4;
            marginLayoutParams.width = M4;
            ((ViewGroup.MarginLayoutParams) dr8Var.getTextView().getLayoutParams()).leftMargin = pl.M(3.0f);
            dr8Var.getChildAt(0).setPadding(pl.M(8.0f), 0, pl.M(8.0f), 0);
        } catch (Exception unused) {
        }
        this.y.addView(this.G, j0f.h(-2.0f, 28.0f, (ag6.a0 ? 3 : 5) | 16));
        x6f.a(this.G);
        this.y.setPadding(pl.M(10.0f), 0, pl.M(10.0f), 0);
        addView(this.y, j0f.d(-2, -1.0f, ag6.a0 ? 3 : 5, 0.0f, 0.0f, 0.0f, 0.0f));
        this.y.setOnClickListener(new dya(this, (byte) 10));
        v79 v79Var = new v79(context, (byte) 4);
        this.b = v79Var;
        rt7.i(v79Var);
        jwb.X(v79Var, lvb.G6, null);
        v79Var.setTextSize(1, 16.0f);
        v79Var.setTypeface(pl.o());
        v79Var.setLines(1);
        v79Var.setMaxLines(1);
        v79Var.setSingleLine(true);
        v79Var.setEllipsize(TextUtils.TruncateAt.END);
        v79Var.setGravity(j0f.y());
        addView(v79Var, j0f.i(-2.0f, -2.0f, 8388611, 71.0f, 9.0f, 70.0f, 0.0f));
        TextView textView3 = new TextView(context);
        this.c = textView3;
        jwb.X(textView3, lvb.z6, null);
        xq8.w(textView3, 1, 13.0f, 1, 1);
        textView3.setSingleLine(true);
        textView3.setGravity(j0f.y());
        addView(textView3, j0f.i(-2.0f, -2.0f, 8388611, 71.0f, 32.0f, 70.0f, 0.0f));
        if (i == 3) {
            ImageView imageView3 = new ImageView(context);
            this.H = imageView3;
            imageView3.setImageResource(R.drawable.msg_close);
            imageView3.setPadding(pl.M(8.0f), pl.M(8.0f), pl.M(8.0f), pl.M(8.0f));
            jwb.s(imageView3, lvb.y6, null, PorterDuff.Mode.SRC_IN);
            int i6 = lvb.i6;
            fg0 f02 = lvb.f0(lvb.w0(null, i6, false), 1, -1);
            fwb M5 = jwb.M(i6);
            imageView3.setBackground(f02);
            jwb.j(imageView3, f02, null, M5, null);
            imageView3.setVisibility(8);
            boolean z3 = ag6.a0;
            addView(imageView3, j0f.d(-2, -2.0f, (z3 ? 3 : 5) | 16, z3 ? 4.0f : 0.0f, 0.0f, z3 ? 0.0f : 4.0f, 0.0f));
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

    @Override // evb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(lvb.m6));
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
                imageView.animate().setListener(new vab(this, z, (byte) 0)).alpha(z ? 1.0f : 0.0f).scaleX(z ? 1.0f : 0.1f).scaleY(z ? 1.0f : 0.1f).setDuration(150L).start();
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
                frameLayout.animate().setListener(new vab(this, z, (byte) 1)).alpha(z ? 1.0f : 0.0f).scaleX(z ? 1.0f : 0.1f).scaleY(z ? 1.0f : 0.1f).setDuration(150L).start();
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
            j63 j63Var = hv3.a;
            duration.setInterpolator(j63Var).withEndAction(new Runnable(this) { // from class: uab
                public final /* synthetic */ xab b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b4 = b3;
                    boolean z2 = z;
                    xab xabVar = this.b;
                    switch (b4) {
                        case 0:
                            if (!z2) {
                                xabVar.n.setVisibility(8);
                                break;
                            }
                            break;
                        case 1:
                            if (z2) {
                                xabVar.y.setVisibility(8);
                                break;
                            }
                            break;
                        default:
                            if (z2) {
                                xabVar.h.setVisibility(8);
                                break;
                            }
                            break;
                    }
                }
            }).start();
            if (this.x) {
                FrameLayout frameLayout = this.y;
                frameLayout.setVisibility(0);
                frameLayout.animate().alpha(fArr[1]).scaleX(fArr2[1]).scaleY(fArr2[1]).setDuration(200L).setInterpolator(j63Var).withEndAction(new Runnable(this) { // from class: uab
                    public final /* synthetic */ xab b;

                    {
                        this.b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b4 = b;
                        boolean z2 = z;
                        xab xabVar = this.b;
                        switch (b4) {
                            case 0:
                                if (!z2) {
                                    xabVar.n.setVisibility(8);
                                    break;
                                }
                                break;
                            case 1:
                                if (z2) {
                                    xabVar.y.setVisibility(8);
                                    break;
                                }
                                break;
                            default:
                                if (z2) {
                                    xabVar.h.setVisibility(8);
                                    break;
                                }
                                break;
                        }
                    }
                }).start();
            } else {
                ImageView imageView2 = this.h;
                imageView2.setVisibility(0);
                imageView2.animate().alpha(fArr[1]).scaleX(fArr2[1]).scaleY(fArr2[1]).setDuration(200L).setInterpolator(j63Var).withEndAction(new Runnable(this) { // from class: uab
                    public final /* synthetic */ xab b;

                    {
                        this.b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b4 = b2;
                        boolean z2 = z;
                        xab xabVar = this.b;
                        switch (b4) {
                            case 0:
                                if (!z2) {
                                    xabVar.n.setVisibility(8);
                                    break;
                                }
                                break;
                            case 1:
                                if (z2) {
                                    xabVar.y.setVisibility(8);
                                    break;
                                }
                                break;
                            default:
                                if (z2) {
                                    xabVar.h.setVisibility(8);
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
        bf0 bf0Var = this.d;
        bf0Var.setVisibility(0);
        v79 v79Var = this.b;
        v79Var.setTranslationY(0.0f);
        v79Var.setText(this.r.set.title);
        boolean z3 = this.r.set.archived;
        TextView textView = this.c;
        if (z3) {
            v79Var.setAlpha(0.5f);
            textView.setAlpha(0.5f);
            bf0Var.setAlpha(0.5f);
        } else {
            v79Var.setAlpha(1.0f);
            textView.setAlpha(1.0f);
            bf0Var.setAlpha(1.0f);
        }
        boolean z4 = tL_messages_stickerSet.set.emojis;
        this.x = z4;
        this.y.setVisibility(z4 ? 0 : 8);
        this.h.setVisibility(this.x ? 8 : 0);
        bf0Var.setColorFilter(null);
        ArrayList<TLRPC.Document> arrayList = tL_messages_stickerSet.documents;
        if (arrayList == null || arrayList.isEmpty()) {
            tL_messages_stickerSet2 = tL_messages_stickerSet;
            textView.setText(ag6.G(0, tL_messages_stickerSet2.set.emojis ? "EmojiCount" : "Stickers", new Object[0]));
            bf0Var.setImageDrawable(null);
            if (tL_messages_stickerSet2.set.thumb_document_id != 0) {
                em.g(nic.t0).b(tL_messages_stickerSet2.set.thumb_document_id, new u87(this, (byte) 2));
            }
        } else {
            textView.setText(ag6.G(arrayList.size(), this.x ? "EmojiCount" : "Stickers", new Object[0]));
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
            rc6.e(1);
            TLObject x = ze4.x(tL_messages_stickerSet.set.thumbs, 90, false, null, false);
            if (x == null) {
                x = document2;
            }
            pnb d = nr3.d(tL_messages_stickerSet.set.thumbs, lvb.a7, 1.0f, false);
            boolean z5 = x instanceof TLRPC.Document;
            lr5 c = z5 ? lr5.c(ze4.x(document2.thumbs, 90, false, null, false), document2) : lr5.k((TLRPC.PhotoSize) x, document2, tL_messages_stickerSet.set.thumb_version);
            String concat = "50_50".concat(!rc6.e(this.x ? 16388 : 1) ? "_firstframe" : "");
            if (z5 && (e97.L2(document2, true) || e97.N4(document2))) {
                if (d != null) {
                    bf0Var.q(lr5.b(document2), concat, d, tL_messages_stickerSet);
                    tL_messages_stickerSet2 = tL_messages_stickerSet;
                } else {
                    bf0Var.j(lr5.b(document2), concat, c, null, 0, tL_messages_stickerSet);
                    tL_messages_stickerSet2 = tL_messages_stickerSet;
                }
                if (e97.C4(document2)) {
                    bf0Var.setColorFilter(lvb.v3);
                }
            } else {
                tL_messages_stickerSet2 = tL_messages_stickerSet;
                if (c == null || c.p != 1) {
                    bf0Var.o(c, concat, "webp", d, tL_messages_stickerSet2);
                } else {
                    bf0Var.o(c, concat, "tgs", d, tL_messages_stickerSet2);
                }
            }
        }
        if (this.s) {
            textView.setText((tL_messages_stickerSet2.set.emojis ? "t.me/addemoji/" : "t.me/addstickers/") + tL_messages_stickerSet2.set.short_name);
        }
    }

    public final void e(int i) {
        AnimatorSet animatorSet = this.I;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.I = null;
        }
        byte b = 15;
        dr8 dr8Var = this.G;
        if (i == 1) {
            dr8Var.b(ag6.M0(2131743472, null), new w10(this, b), false);
        } else if (i == 2) {
            dr8Var.b(ag6.M0(2131745753, null), new w10(this, b), false);
        }
        dr8Var.setEnabled(i == 1 || i == 2);
        boolean z = i == 3;
        TextView textView = this.E;
        textView.setEnabled(z);
        boolean z2 = i == 4;
        TextView textView2 = this.F;
        textView2.setEnabled(z2);
        dr8Var.setAlpha((i == 1 || i == 2) ? 1.0f : 0.0f);
        dr8Var.setScaleX((i == 1 || i == 2) ? 1.0f : 0.6f);
        dr8Var.setScaleY((i == 1 || i == 2) ? 1.0f : 0.6f);
        dr8Var.setVisibility((i == 1 || i == 2) ? 0 : 8);
        textView.setAlpha(i == 3 ? 1.0f : 0.0f);
        textView.setScaleX(i == 3 ? 1.0f : 0.6f);
        textView.setScaleY(i == 3 ? 1.0f : 0.6f);
        textView.setVisibility(i == 3 ? 0 : 8);
        textView2.setAlpha(i == 4 ? 1.0f : 0.0f);
        textView2.setScaleX(i == 4 ? 1.0f : 0.6f);
        textView2.setScaleY(i != 4 ? 0.6f : 1.0f);
        textView2.setVisibility(i != 4 ? 8 : 0);
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(pl.M(58.0f), TLObject.FLAG_30);
        FrameLayout frameLayout = this.y;
        frameLayout.measure(-2146483649, makeMeasureSpec);
        int measuredWidth = frameLayout.getMeasuredWidth() + pl.M(26.0f);
        boolean z3 = ag6.a0;
        TextView textView3 = this.c;
        v79 v79Var = this.b;
        if (z3) {
            ((ViewGroup.MarginLayoutParams) v79Var.getLayoutParams()).leftMargin = measuredWidth;
            ((ViewGroup.MarginLayoutParams) textView3.getLayoutParams()).leftMargin = measuredWidth;
        } else {
            ((ViewGroup.MarginLayoutParams) v79Var.getLayoutParams()).rightMargin = measuredWidth;
            ((ViewGroup.MarginLayoutParams) textView3.getLayoutParams()).rightMargin = measuredWidth;
        }
    }

    public TLRPC.TL_messages_stickerSet getStickersSet() {
        return this.r;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        if (this.f) {
            canvas.drawLine(ag6.a0 ? 0.0f : pl.M(71.0f), getHeight() - 1, (getWidth() - getPaddingRight()) - (ag6.a0 ? pl.M(71.0f) : 0), getHeight() - 1, lvb.j0);
        }
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        di2 di2Var = this.e;
        if (di2Var == null || !di2Var.a.q) {
            return;
        }
        accessibilityNodeInfo.setCheckable(true);
        accessibilityNodeInfo.setChecked(true);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(pl.M(58.0f) + (this.f ? 1 : 0), TLObject.FLAG_30));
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
        ImageView imageView = this.H;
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

    @Override // evb
    public final void updateColors() {
    }
}
