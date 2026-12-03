// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.text.style.ClickableSpan;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public class zqb extends FrameLayout implements otb {
    public final kva a;
    public final yqb b;
    public final yqb c;
    public final ImageView d;
    public boolean e;
    public boolean f;
    public final boolean h;
    public final rtb n;

    public zqb(int i, rtb rtbVar, Context context, boolean z, boolean z2) {
        super(context);
        this.n = rtbVar;
        final byte b = 0;
        final byte b2 = 1;
        boolean z3 = z || z2;
        this.h = z3;
        kva kvaVar = new kva(rtbVar, context, true);
        this.a = kvaVar;
        kvaVar.setOnLinkLongPressListener(new la6(this) { // from class: xqb
            public final /* synthetic */ zqb b;

            {
                this.b = this;
            }

            @Override // la6
            public final void a(ClickableSpan clickableSpan) {
                byte b3 = b;
                zqb zqbVar = this.b;
                switch (b3) {
                    case 0:
                        if (clickableSpan != null) {
                            try {
                                zqbVar.performHapticFeedback(0, 1);
                            } catch (Exception unused) {
                            }
                            clickableSpan.onClick(zqbVar.a);
                            break;
                        }
                        break;
                    case 1:
                        if (clickableSpan != null) {
                            try {
                                zqbVar.performHapticFeedback(0, 1);
                            } catch (Exception unused2) {
                            }
                            clickableSpan.onClick(zqbVar.b);
                            break;
                        }
                        break;
                    default:
                        if (clickableSpan != null) {
                            try {
                                zqbVar.performHapticFeedback(0, 1);
                            } catch (Exception unused3) {
                            }
                            clickableSpan.onClick(zqbVar.b);
                            break;
                        }
                        break;
                }
            }
        });
        kvaVar.setTextSize(1, 16.0f);
        kvaVar.setGravity(of6.a0 ? 5 : 3);
        if (z) {
            setMinimumHeight(ol.M(60.0f));
        } else {
            kvaVar.setLines(1);
            kvaVar.setMaxLines(1);
            kvaVar.setSingleLine(true);
        }
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        kvaVar.setEllipsize(truncateAt);
        final byte b3 = 2;
        kvaVar.setImportantForAccessibility(2);
        kvaVar.setPadding(ol.M(6.0f), ol.M(2.0f), ol.M(6.0f), ol.M(5.0f));
        float f = i - 6;
        addView(kvaVar, sye.d(-2, -2.0f, of6.a0 ? 5 : 3, f, 6.0f, f, z ? 27.0f : 0.0f));
        yqb yqbVar = new yqb(this, context, rtbVar, (byte) 0);
        this.b = yqbVar;
        yqbVar.setOnLinkLongPressListener(new la6(this) { // from class: xqb
            public final /* synthetic */ zqb b;

            {
                this.b = this;
            }

            @Override // la6
            public final void a(ClickableSpan clickableSpan) {
                byte b32 = b2;
                zqb zqbVar = this.b;
                switch (b32) {
                    case 0:
                        if (clickableSpan != null) {
                            try {
                                zqbVar.performHapticFeedback(0, 1);
                            } catch (Exception unused) {
                            }
                            clickableSpan.onClick(zqbVar.a);
                            break;
                        }
                        break;
                    case 1:
                        if (clickableSpan != null) {
                            try {
                                zqbVar.performHapticFeedback(0, 1);
                            } catch (Exception unused2) {
                            }
                            clickableSpan.onClick(zqbVar.b);
                            break;
                        }
                        break;
                    default:
                        if (clickableSpan != null) {
                            try {
                                zqbVar.performHapticFeedback(0, 1);
                            } catch (Exception unused3) {
                            }
                            clickableSpan.onClick(zqbVar.b);
                            break;
                        }
                        break;
                }
            }
        });
        if (z2) {
            setMinimumHeight(ol.M(60.0f));
        } else {
            yqbVar.setLines(1);
            yqbVar.setSingleLine(true);
        }
        yqbVar.setTextSize(1, 13.0f);
        yqbVar.setGravity(of6.a0 ? 5 : 3);
        yqbVar.setImportantForAccessibility(2);
        yqbVar.setEllipsize(truncateAt);
        yqbVar.setPadding(0, ol.M(1.0f), 0, ol.M(6.0f));
        boolean z4 = of6.a0;
        if (z) {
            int i2 = (z4 ? 5 : 3) | 80;
            float f2 = i;
            addView(yqbVar, sye.d(-1, -2.0f, i2, f2, 32.0f, f2, 4.0f));
        } else {
            int i3 = z4 ? 5 : 3;
            float f3 = i;
            addView(yqbVar, sye.d(-1, -2.0f, i3, f3, 32.0f, f3, 4.0f));
        }
        yqb yqbVar2 = new yqb(this, context, rtbVar, (byte) 1);
        this.c = yqbVar2;
        yqbVar2.setOnLinkLongPressListener(new la6(this) { // from class: xqb
            public final /* synthetic */ zqb b;

            {
                this.b = this;
            }

            @Override // la6
            public final void a(ClickableSpan clickableSpan) {
                byte b32 = b3;
                zqb zqbVar = this.b;
                switch (b32) {
                    case 0:
                        if (clickableSpan != null) {
                            try {
                                zqbVar.performHapticFeedback(0, 1);
                            } catch (Exception unused) {
                            }
                            clickableSpan.onClick(zqbVar.a);
                            break;
                        }
                        break;
                    case 1:
                        if (clickableSpan != null) {
                            try {
                                zqbVar.performHapticFeedback(0, 1);
                            } catch (Exception unused2) {
                            }
                            clickableSpan.onClick(zqbVar.b);
                            break;
                        }
                        break;
                    default:
                        if (clickableSpan != null) {
                            try {
                                zqbVar.performHapticFeedback(0, 1);
                            } catch (Exception unused3) {
                            }
                            clickableSpan.onClick(zqbVar.b);
                            break;
                        }
                        break;
                }
            }
        });
        this.h = z3;
        if (z3) {
            setMinimumHeight(ol.M(60.0f));
        } else {
            yqbVar2.setLines(1);
            yqbVar2.setSingleLine(true);
        }
        yqbVar2.setTextSize(1, 13.0f);
        yqbVar2.setGravity(of6.a0 ? 3 : 5);
        yqbVar2.setImportantForAccessibility(2);
        yqbVar2.setEllipsize(truncateAt);
        yqbVar2.setPadding(0, ol.M(1.0f), 0, ol.M(6.0f));
        boolean z5 = of6.a0;
        if (z) {
            float f4 = i;
            addView(yqbVar2, sye.d(-1, -2.0f, (z5 ? 5 : 3) | 80, f4, 32.0f, f4, 4.0f));
        } else {
            float f5 = i;
            addView(yqbVar2, sye.d(-1, -2.0f, z5 ? 5 : 3, f5, 32.0f, f5, 4.0f));
        }
        updateColors();
        ImageView imageView = new ImageView(context);
        this.d = imageView;
        imageView.setImportantForAccessibility(2);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        addView(imageView, sye.i(48.0f, 48.0f, 8388629, 0.0f, 0.0f, 12.0f, 0.0f));
    }

    public final void b(Drawable drawable, String str) {
        ((ViewGroup.MarginLayoutParams) this.b.getLayoutParams()).rightMargin = (of6.a0 || drawable == null) ? ol.M(23.0f) : ol.M(58.0f);
        ImageView imageView = this.d;
        imageView.setImageDrawable(drawable);
        imageView.setFocusable(drawable != null);
        imageView.setContentDescription(str);
        if (drawable == null) {
            imageView.setBackground(null);
            imageView.setImportantForAccessibility(2);
        } else {
            int M = ol.M(48.0f);
            int i = wtb.i6;
            rtb rtbVar = this.n;
            eg0 h0 = wtb.h0(M, 0, wtb.v0(i, rtbVar));
            qub M2 = uub.M(i);
            imageView.setBackground(h0);
            uub.j(imageView, h0, null, M2, rtbVar);
            imageView.setImportantForAccessibility(1);
        }
        int M3 = ol.M(23.0f) + (drawable != null ? ol.M(48.0f) : 0);
        boolean z = of6.a0;
        kva kvaVar = this.a;
        if (z) {
            ((ViewGroup.MarginLayoutParams) kvaVar.getLayoutParams()).leftMargin = M3;
        } else {
            ((ViewGroup.MarginLayoutParams) kvaVar.getLayoutParams()).rightMargin = M3;
        }
        kvaVar.requestLayout();
    }

    public final void c(CharSequence charSequence, CharSequence charSequence2, boolean z) {
        this.a.setText(charSequence);
        this.b.setText(charSequence2);
        this.c.setVisibility(8);
        this.e = z;
        setWillNotDraw(!z);
    }

    public final void d(CharSequence charSequence, String str, String str2) {
        this.a.setText(charSequence);
        this.b.setText(str);
        yqb yqbVar = this.c;
        yqbVar.setVisibility(0);
        yqbVar.setText(str2);
        this.e = false;
        setWillNotDraw(true);
    }

    public ImageView getImageView() {
        return this.d;
    }

    @Override // android.view.View
    public final void invalidate() {
        super.invalidate();
        this.a.invalidate();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        if (this.e) {
            rtb rtbVar = this.n;
            Paint e = rtbVar != null ? rtbVar.e("paintDivider") : wtb.j0;
            if (e == null) {
                e = wtb.j0;
            }
            canvas.drawLine(of6.a0 ? 0.0f : ol.M(20.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (of6.a0 ? ol.M(20.0f) : 0), getMeasuredHeight() - 1, e);
        }
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        CharSequence text = this.a.getText();
        CharSequence text2 = this.b.getText();
        if (TextUtils.isEmpty(text) || TextUtils.isEmpty(text2)) {
            return;
        }
        StringBuilder sb = new StringBuilder();
        sb.append((Object) (this.f ? text2 : text));
        sb.append(": ");
        if (!this.f) {
            text = text2;
        }
        sb.append((Object) text);
        accessibilityNodeInfo.setText(sb.toString());
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30);
        if (!this.h) {
            i2 = View.MeasureSpec.makeMeasureSpec(ol.M(60.0f) + (this.e ? 1 : 0), TLObject.FLAG_30);
        }
        super.onMeasure(makeMeasureSpec, i2);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int x = (int) motionEvent.getX();
        yqb yqbVar = this.b;
        boolean z = yqbVar.b(x - yqbVar.getLeft(), ((int) motionEvent.getY()) - yqbVar.getTop()) != null;
        if (!z) {
            int x2 = (int) motionEvent.getX();
            kva kvaVar = this.a;
            z = kvaVar.a(x2 - kvaVar.getLeft(), ((int) motionEvent.getY()) - kvaVar.getTop()) != null;
        }
        if (z) {
            return true;
        }
        return super.onTouchEvent(motionEvent);
    }

    public void setContentDescriptionValueFirst(boolean z) {
        this.f = z;
    }

    public void setImage(Drawable drawable) {
        b(drawable, null);
    }

    public void setImageClickListener(View.OnClickListener onClickListener) {
        ImageView imageView = this.d;
        imageView.setOnClickListener(onClickListener);
        if (onClickListener == null) {
            imageView.setClickable(false);
        }
    }

    @Override // otb
    public final void updateColors() {
        int i = wtb.Xc;
        rtb rtbVar = this.n;
        int a = a(wtb.v0(i, rtbVar));
        kva kvaVar = this.a;
        kvaVar.setLinkTextColor(a);
        kvaVar.setTextColor(wtb.v0(wtb.G6, rtbVar));
        kvaVar.invalidate();
        int a2 = a(wtb.v0(i, rtbVar));
        yqb yqbVar = this.b;
        yqbVar.setLinkTextColor(a2);
        int i2 = wtb.z6;
        yqbVar.setTextColor(wtb.v0(i2, rtbVar));
        this.c.setTextColor(wtb.v0(i2, rtbVar));
        yqbVar.invalidate();
    }

    public int a(int i) {
        return i;
    }

    @Override // otb
    public final void addColorKeys(HashSet hashSet) {
    }

    public zqb(rtb rtbVar, Context context, boolean z) {
        this(23, rtbVar, context, z, false);
    }
}
