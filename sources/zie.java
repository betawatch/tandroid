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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public class zie extends FrameLayout implements rle {
    public final qza a;
    public final yie b;
    public final yie c;
    public final ImageView d;
    public boolean e;
    public boolean f;
    public final boolean h;
    public final ule n;

    public zie(int i, ule uleVar, Context context, boolean z, boolean z2) {
        super(context);
        this.n = uleVar;
        final byte b = 0;
        final byte b2 = 1;
        boolean z3 = z || z2;
        this.h = z3;
        qza qzaVar = new qza(uleVar, context, true);
        this.a = qzaVar;
        qzaVar.setOnLinkLongPressListener(new nd6(this) { // from class: xie
            public final /* synthetic */ zie b;

            {
                this.b = this;
            }

            @Override // nd6
            public final void a(ClickableSpan clickableSpan) {
                byte b3 = b;
                zie zieVar = this.b;
                switch (b3) {
                    case 0:
                        if (clickableSpan != null) {
                            try {
                                zieVar.performHapticFeedback(0, 1);
                            } catch (Exception unused) {
                            }
                            clickableSpan.onClick(zieVar.a);
                            break;
                        }
                        break;
                    case 1:
                        if (clickableSpan != null) {
                            try {
                                zieVar.performHapticFeedback(0, 1);
                            } catch (Exception unused2) {
                            }
                            clickableSpan.onClick(zieVar.b);
                            break;
                        }
                        break;
                    default:
                        if (clickableSpan != null) {
                            try {
                                zieVar.performHapticFeedback(0, 1);
                            } catch (Exception unused3) {
                            }
                            clickableSpan.onClick(zieVar.b);
                            break;
                        }
                        break;
                }
            }
        });
        qzaVar.setTextSize(1, 16.0f);
        qzaVar.setGravity(fj6.a0 ? 5 : 3);
        if (z) {
            setMinimumHeight(nm.M(60.0f));
        } else {
            qzaVar.setLines(1);
            qzaVar.setMaxLines(1);
            qzaVar.setSingleLine(true);
        }
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        qzaVar.setEllipsize(truncateAt);
        final byte b3 = 2;
        qzaVar.setImportantForAccessibility(2);
        qzaVar.setPadding(nm.M(6.0f), nm.M(2.0f), nm.M(6.0f), nm.M(5.0f));
        float f = i - 6;
        addView(qzaVar, euh.d(-2, -2.0f, fj6.a0 ? 5 : 3, f, 6.0f, f, z ? 27.0f : 0.0f));
        yie yieVar = new yie(this, context, uleVar, (byte) 0);
        this.b = yieVar;
        yieVar.setOnLinkLongPressListener(new nd6(this) { // from class: xie
            public final /* synthetic */ zie b;

            {
                this.b = this;
            }

            @Override // nd6
            public final void a(ClickableSpan clickableSpan) {
                byte b32 = b2;
                zie zieVar = this.b;
                switch (b32) {
                    case 0:
                        if (clickableSpan != null) {
                            try {
                                zieVar.performHapticFeedback(0, 1);
                            } catch (Exception unused) {
                            }
                            clickableSpan.onClick(zieVar.a);
                            break;
                        }
                        break;
                    case 1:
                        if (clickableSpan != null) {
                            try {
                                zieVar.performHapticFeedback(0, 1);
                            } catch (Exception unused2) {
                            }
                            clickableSpan.onClick(zieVar.b);
                            break;
                        }
                        break;
                    default:
                        if (clickableSpan != null) {
                            try {
                                zieVar.performHapticFeedback(0, 1);
                            } catch (Exception unused3) {
                            }
                            clickableSpan.onClick(zieVar.b);
                            break;
                        }
                        break;
                }
            }
        });
        if (z2) {
            setMinimumHeight(nm.M(60.0f));
        } else {
            yieVar.setLines(1);
            yieVar.setSingleLine(true);
        }
        yieVar.setTextSize(1, 13.0f);
        yieVar.setGravity(fj6.a0 ? 5 : 3);
        yieVar.setImportantForAccessibility(2);
        yieVar.setEllipsize(truncateAt);
        yieVar.setPadding(0, nm.M(1.0f), 0, nm.M(6.0f));
        boolean z4 = fj6.a0;
        if (z) {
            int i2 = (z4 ? 5 : 3) | 80;
            float f2 = i;
            addView(yieVar, euh.d(-1, -2.0f, i2, f2, 32.0f, f2, 4.0f));
        } else {
            int i3 = z4 ? 5 : 3;
            float f3 = i;
            addView(yieVar, euh.d(-1, -2.0f, i3, f3, 32.0f, f3, 4.0f));
        }
        yie yieVar2 = new yie(this, context, uleVar, (byte) 1);
        this.c = yieVar2;
        yieVar2.setOnLinkLongPressListener(new nd6(this) { // from class: xie
            public final /* synthetic */ zie b;

            {
                this.b = this;
            }

            @Override // nd6
            public final void a(ClickableSpan clickableSpan) {
                byte b32 = b3;
                zie zieVar = this.b;
                switch (b32) {
                    case 0:
                        if (clickableSpan != null) {
                            try {
                                zieVar.performHapticFeedback(0, 1);
                            } catch (Exception unused) {
                            }
                            clickableSpan.onClick(zieVar.a);
                            break;
                        }
                        break;
                    case 1:
                        if (clickableSpan != null) {
                            try {
                                zieVar.performHapticFeedback(0, 1);
                            } catch (Exception unused2) {
                            }
                            clickableSpan.onClick(zieVar.b);
                            break;
                        }
                        break;
                    default:
                        if (clickableSpan != null) {
                            try {
                                zieVar.performHapticFeedback(0, 1);
                            } catch (Exception unused3) {
                            }
                            clickableSpan.onClick(zieVar.b);
                            break;
                        }
                        break;
                }
            }
        });
        this.h = z3;
        if (z3) {
            setMinimumHeight(nm.M(60.0f));
        } else {
            yieVar2.setLines(1);
            yieVar2.setSingleLine(true);
        }
        yieVar2.setTextSize(1, 13.0f);
        yieVar2.setGravity(fj6.a0 ? 3 : 5);
        yieVar2.setImportantForAccessibility(2);
        yieVar2.setEllipsize(truncateAt);
        yieVar2.setPadding(0, nm.M(1.0f), 0, nm.M(6.0f));
        boolean z5 = fj6.a0;
        if (z) {
            float f4 = i;
            addView(yieVar2, euh.d(-1, -2.0f, (z5 ? 5 : 3) | 80, f4, 32.0f, f4, 4.0f));
        } else {
            float f5 = i;
            addView(yieVar2, euh.d(-1, -2.0f, z5 ? 5 : 3, f5, 32.0f, f5, 4.0f));
        }
        updateColors();
        ImageView imageView = new ImageView(context);
        this.d = imageView;
        imageView.setImportantForAccessibility(2);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        addView(imageView, euh.i(48.0f, 48.0f, 8388629, 0.0f, 0.0f, 12.0f, 0.0f));
    }

    public final void b(Drawable drawable, String str) {
        ((ViewGroup.MarginLayoutParams) this.b.getLayoutParams()).rightMargin = (fj6.a0 || drawable == null) ? nm.M(23.0f) : nm.M(58.0f);
        ImageView imageView = this.d;
        imageView.setImageDrawable(drawable);
        imageView.setFocusable(drawable != null);
        imageView.setContentDescription(str);
        if (drawable == null) {
            imageView.setBackground(null);
            imageView.setImportantForAccessibility(2);
        } else {
            int M = nm.M(48.0f);
            int i = yle.c6;
            ule uleVar = this.n;
            qw9 g0 = yle.g0(M, 0, yle.u0(i, uleVar));
            wme M2 = ane.M(i);
            imageView.setBackground(g0);
            ane.j(imageView, g0, null, M2, uleVar);
            imageView.setImportantForAccessibility(1);
        }
        int M3 = nm.M(23.0f) + (drawable != null ? nm.M(48.0f) : 0);
        boolean z = fj6.a0;
        qza qzaVar = this.a;
        if (z) {
            ((ViewGroup.MarginLayoutParams) qzaVar.getLayoutParams()).leftMargin = M3;
        } else {
            ((ViewGroup.MarginLayoutParams) qzaVar.getLayoutParams()).rightMargin = M3;
        }
        qzaVar.requestLayout();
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
        yie yieVar = this.c;
        yieVar.setVisibility(0);
        yieVar.setText(str2);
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
            ule uleVar = this.n;
            Paint c = uleVar != null ? uleVar.c("paintDivider") : yle.h0;
            if (c == null) {
                c = yle.h0;
            }
            canvas.drawLine(fj6.a0 ? 0.0f : nm.M(20.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (fj6.a0 ? nm.M(20.0f) : 0), getMeasuredHeight() - 1, c);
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
            i2 = View.MeasureSpec.makeMeasureSpec(nm.M(60.0f) + (this.e ? 1 : 0), TLObject.FLAG_30);
        }
        super.onMeasure(makeMeasureSpec, i2);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int x = (int) motionEvent.getX();
        yie yieVar = this.b;
        boolean z = yieVar.b(x - yieVar.getLeft(), ((int) motionEvent.getY()) - yieVar.getTop()) != null;
        if (!z) {
            int x2 = (int) motionEvent.getX();
            qza qzaVar = this.a;
            z = qzaVar.a(x2 - qzaVar.getLeft(), ((int) motionEvent.getY()) - qzaVar.getTop()) != null;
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

    @Override // rle
    public final void updateColors() {
        int i = yle.Rc;
        ule uleVar = this.n;
        int a = a(yle.u0(i, uleVar));
        qza qzaVar = this.a;
        qzaVar.setLinkTextColor(a);
        qzaVar.setTextColor(yle.u0(yle.A6, uleVar));
        qzaVar.invalidate();
        int a2 = a(yle.u0(i, uleVar));
        yie yieVar = this.b;
        yieVar.setLinkTextColor(a2);
        int i2 = yle.t6;
        yieVar.setTextColor(yle.u0(i2, uleVar));
        this.c.setTextColor(yle.u0(i2, uleVar));
        yieVar.invalidate();
    }

    public int a(int i) {
        return i;
    }

    @Override // rle
    public final void addColorKeys(HashSet hashSet) {
    }

    public zie(ule uleVar, Context context, boolean z) {
        this(23, uleVar, context, z, false);
    }
}
