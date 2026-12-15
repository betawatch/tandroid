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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public class zub extends FrameLayout implements oxb {
    public final hza a;
    public final yub b;
    public final yub c;
    public final ImageView d;
    public boolean e;
    public boolean f;
    public final boolean h;
    public final rxb n;

    public zub(int i, rxb rxbVar, Context context, boolean z, boolean z2) {
        super(context);
        this.n = rxbVar;
        final byte b = 0;
        final byte b2 = 1;
        boolean z3 = z || z2;
        this.h = z3;
        hza hzaVar = new hza(rxbVar, context, true);
        this.a = hzaVar;
        hzaVar.setOnLinkLongPressListener(new cd6(this) { // from class: xub
            public final /* synthetic */ zub b;

            {
                this.b = this;
            }

            @Override // cd6
            public final void a(ClickableSpan clickableSpan) {
                byte b3 = b;
                zub zubVar = this.b;
                switch (b3) {
                    case 0:
                        if (clickableSpan != null) {
                            try {
                                zubVar.performHapticFeedback(0, 1);
                            } catch (Exception unused) {
                            }
                            clickableSpan.onClick(zubVar.a);
                            break;
                        }
                        break;
                    case 1:
                        if (clickableSpan != null) {
                            try {
                                zubVar.performHapticFeedback(0, 1);
                            } catch (Exception unused2) {
                            }
                            clickableSpan.onClick(zubVar.b);
                            break;
                        }
                        break;
                    default:
                        if (clickableSpan != null) {
                            try {
                                zubVar.performHapticFeedback(0, 1);
                            } catch (Exception unused3) {
                            }
                            clickableSpan.onClick(zubVar.b);
                            break;
                        }
                        break;
                }
            }
        });
        hzaVar.setTextSize(1, 16.0f);
        hzaVar.setGravity(fi6.a0 ? 5 : 3);
        if (z) {
            setMinimumHeight(bm.M(60.0f));
        } else {
            hzaVar.setLines(1);
            hzaVar.setMaxLines(1);
            hzaVar.setSingleLine(true);
        }
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        hzaVar.setEllipsize(truncateAt);
        final byte b3 = 2;
        hzaVar.setImportantForAccessibility(2);
        hzaVar.setPadding(bm.M(6.0f), bm.M(2.0f), bm.M(6.0f), bm.M(5.0f));
        float f = i - 6;
        addView(hzaVar, x2f.d(-2, -2.0f, fi6.a0 ? 5 : 3, f, 6.0f, f, z ? 27.0f : 0.0f));
        yub yubVar = new yub(this, context, rxbVar, (byte) 0);
        this.b = yubVar;
        yubVar.setOnLinkLongPressListener(new cd6(this) { // from class: xub
            public final /* synthetic */ zub b;

            {
                this.b = this;
            }

            @Override // cd6
            public final void a(ClickableSpan clickableSpan) {
                byte b32 = b2;
                zub zubVar = this.b;
                switch (b32) {
                    case 0:
                        if (clickableSpan != null) {
                            try {
                                zubVar.performHapticFeedback(0, 1);
                            } catch (Exception unused) {
                            }
                            clickableSpan.onClick(zubVar.a);
                            break;
                        }
                        break;
                    case 1:
                        if (clickableSpan != null) {
                            try {
                                zubVar.performHapticFeedback(0, 1);
                            } catch (Exception unused2) {
                            }
                            clickableSpan.onClick(zubVar.b);
                            break;
                        }
                        break;
                    default:
                        if (clickableSpan != null) {
                            try {
                                zubVar.performHapticFeedback(0, 1);
                            } catch (Exception unused3) {
                            }
                            clickableSpan.onClick(zubVar.b);
                            break;
                        }
                        break;
                }
            }
        });
        if (z2) {
            setMinimumHeight(bm.M(60.0f));
        } else {
            yubVar.setLines(1);
            yubVar.setSingleLine(true);
        }
        yubVar.setTextSize(1, 13.0f);
        yubVar.setGravity(fi6.a0 ? 5 : 3);
        yubVar.setImportantForAccessibility(2);
        yubVar.setEllipsize(truncateAt);
        yubVar.setPadding(0, bm.M(1.0f), 0, bm.M(6.0f));
        boolean z4 = fi6.a0;
        if (z) {
            int i2 = (z4 ? 5 : 3) | 80;
            float f2 = i;
            addView(yubVar, x2f.d(-1, -2.0f, i2, f2, 32.0f, f2, 4.0f));
        } else {
            int i3 = z4 ? 5 : 3;
            float f3 = i;
            addView(yubVar, x2f.d(-1, -2.0f, i3, f3, 32.0f, f3, 4.0f));
        }
        yub yubVar2 = new yub(this, context, rxbVar, (byte) 1);
        this.c = yubVar2;
        yubVar2.setOnLinkLongPressListener(new cd6(this) { // from class: xub
            public final /* synthetic */ zub b;

            {
                this.b = this;
            }

            @Override // cd6
            public final void a(ClickableSpan clickableSpan) {
                byte b32 = b3;
                zub zubVar = this.b;
                switch (b32) {
                    case 0:
                        if (clickableSpan != null) {
                            try {
                                zubVar.performHapticFeedback(0, 1);
                            } catch (Exception unused) {
                            }
                            clickableSpan.onClick(zubVar.a);
                            break;
                        }
                        break;
                    case 1:
                        if (clickableSpan != null) {
                            try {
                                zubVar.performHapticFeedback(0, 1);
                            } catch (Exception unused2) {
                            }
                            clickableSpan.onClick(zubVar.b);
                            break;
                        }
                        break;
                    default:
                        if (clickableSpan != null) {
                            try {
                                zubVar.performHapticFeedback(0, 1);
                            } catch (Exception unused3) {
                            }
                            clickableSpan.onClick(zubVar.b);
                            break;
                        }
                        break;
                }
            }
        });
        this.h = z3;
        if (z3) {
            setMinimumHeight(bm.M(60.0f));
        } else {
            yubVar2.setLines(1);
            yubVar2.setSingleLine(true);
        }
        yubVar2.setTextSize(1, 13.0f);
        yubVar2.setGravity(fi6.a0 ? 3 : 5);
        yubVar2.setImportantForAccessibility(2);
        yubVar2.setEllipsize(truncateAt);
        yubVar2.setPadding(0, bm.M(1.0f), 0, bm.M(6.0f));
        boolean z5 = fi6.a0;
        if (z) {
            float f4 = i;
            addView(yubVar2, x2f.d(-1, -2.0f, (z5 ? 5 : 3) | 80, f4, 32.0f, f4, 4.0f));
        } else {
            float f5 = i;
            addView(yubVar2, x2f.d(-1, -2.0f, z5 ? 5 : 3, f5, 32.0f, f5, 4.0f));
        }
        updateColors();
        ImageView imageView = new ImageView(context);
        this.d = imageView;
        imageView.setImportantForAccessibility(2);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        addView(imageView, x2f.i(48.0f, 48.0f, 8388629, 0.0f, 0.0f, 12.0f, 0.0f));
    }

    public final void b(Drawable drawable, String str) {
        ((ViewGroup.MarginLayoutParams) this.b.getLayoutParams()).rightMargin = (fi6.a0 || drawable == null) ? bm.M(23.0f) : bm.M(58.0f);
        ImageView imageView = this.d;
        imageView.setImageDrawable(drawable);
        imageView.setFocusable(drawable != null);
        imageView.setContentDescription(str);
        if (drawable == null) {
            imageView.setBackground(null);
            imageView.setImportantForAccessibility(2);
        } else {
            int M = bm.M(48.0f);
            int i = vxb.c6;
            rxb rxbVar = this.n;
            tv9 f0 = vxb.f0(M, 0, vxb.u0(i, rxbVar));
            tyb M2 = xyb.M(i);
            imageView.setBackground(f0);
            xyb.j(imageView, f0, null, M2, rxbVar);
            imageView.setImportantForAccessibility(1);
        }
        int M3 = bm.M(23.0f) + (drawable != null ? bm.M(48.0f) : 0);
        boolean z = fi6.a0;
        hza hzaVar = this.a;
        if (z) {
            ((ViewGroup.MarginLayoutParams) hzaVar.getLayoutParams()).leftMargin = M3;
        } else {
            ((ViewGroup.MarginLayoutParams) hzaVar.getLayoutParams()).rightMargin = M3;
        }
        hzaVar.requestLayout();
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
        yub yubVar = this.c;
        yubVar.setVisibility(0);
        yubVar.setText(str2);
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
            rxb rxbVar = this.n;
            Paint c = rxbVar != null ? rxbVar.c("paintDivider") : vxb.h0;
            if (c == null) {
                c = vxb.h0;
            }
            canvas.drawLine(fi6.a0 ? 0.0f : bm.M(20.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (fi6.a0 ? bm.M(20.0f) : 0), getMeasuredHeight() - 1, c);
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
            i2 = View.MeasureSpec.makeMeasureSpec(bm.M(60.0f) + (this.e ? 1 : 0), TLObject.FLAG_30);
        }
        super.onMeasure(makeMeasureSpec, i2);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int x = (int) motionEvent.getX();
        yub yubVar = this.b;
        boolean z = yubVar.b(x - yubVar.getLeft(), ((int) motionEvent.getY()) - yubVar.getTop()) != null;
        if (!z) {
            int x2 = (int) motionEvent.getX();
            hza hzaVar = this.a;
            z = hzaVar.a(x2 - hzaVar.getLeft(), ((int) motionEvent.getY()) - hzaVar.getTop()) != null;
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

    @Override // oxb
    public final void updateColors() {
        int i = vxb.Rc;
        rxb rxbVar = this.n;
        int a = a(vxb.u0(i, rxbVar));
        hza hzaVar = this.a;
        hzaVar.setLinkTextColor(a);
        hzaVar.setTextColor(vxb.u0(vxb.A6, rxbVar));
        hzaVar.invalidate();
        int a2 = a(vxb.u0(i, rxbVar));
        yub yubVar = this.b;
        yubVar.setLinkTextColor(a2);
        int i2 = vxb.t6;
        yubVar.setTextColor(vxb.u0(i2, rxbVar));
        this.c.setTextColor(vxb.u0(i2, rxbVar));
        yubVar.invalidate();
    }

    public int a(int i) {
        return i;
    }

    @Override // oxb
    public final void addColorKeys(HashSet hashSet) {
    }

    public zub(rxb rxbVar, Context context, boolean z) {
        this(23, rxbVar, context, z, false);
    }
}
