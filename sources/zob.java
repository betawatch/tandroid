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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public class zob extends FrameLayout implements qrb {
    public final nta a;
    public final yob b;
    public final yob c;
    public final ImageView d;
    public boolean e;
    public boolean f;
    public final boolean h;
    public final trb n;

    public zob(int i, trb trbVar, Context context, boolean z, boolean z2) {
        super(context);
        this.n = trbVar;
        final byte b = 0;
        final byte b2 = 1;
        boolean z3 = z || z2;
        this.h = z3;
        nta ntaVar = new nta(trbVar, context, true);
        this.a = ntaVar;
        ntaVar.setOnLinkLongPressListener(new u86(this) { // from class: xob
            public final /* synthetic */ zob b;

            {
                this.b = this;
            }

            @Override // u86
            public final void a(ClickableSpan clickableSpan) {
                byte b3 = b;
                zob zobVar = this.b;
                switch (b3) {
                    case 0:
                        if (clickableSpan != null) {
                            try {
                                zobVar.performHapticFeedback(0, 1);
                            } catch (Exception unused) {
                            }
                            clickableSpan.onClick(zobVar.a);
                            break;
                        }
                        break;
                    case 1:
                        if (clickableSpan != null) {
                            try {
                                zobVar.performHapticFeedback(0, 1);
                            } catch (Exception unused2) {
                            }
                            clickableSpan.onClick(zobVar.b);
                            break;
                        }
                        break;
                    default:
                        if (clickableSpan != null) {
                            try {
                                zobVar.performHapticFeedback(0, 1);
                            } catch (Exception unused3) {
                            }
                            clickableSpan.onClick(zobVar.b);
                            break;
                        }
                        break;
                }
            }
        });
        ntaVar.setTextSize(1, 16.0f);
        ntaVar.setGravity(xd6.a0 ? 5 : 3);
        if (z) {
            setMinimumHeight(hl.M(60.0f));
        } else {
            ntaVar.setLines(1);
            ntaVar.setMaxLines(1);
            ntaVar.setSingleLine(true);
        }
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        ntaVar.setEllipsize(truncateAt);
        final byte b3 = 2;
        ntaVar.setImportantForAccessibility(2);
        ntaVar.setPadding(hl.M(6.0f), hl.M(2.0f), hl.M(6.0f), hl.M(5.0f));
        float f = i - 6;
        addView(ntaVar, rwe.d(-2, -2.0f, xd6.a0 ? 5 : 3, f, 6.0f, f, z ? 27.0f : 0.0f));
        yob yobVar = new yob(this, context, trbVar, (byte) 0);
        this.b = yobVar;
        yobVar.setOnLinkLongPressListener(new u86(this) { // from class: xob
            public final /* synthetic */ zob b;

            {
                this.b = this;
            }

            @Override // u86
            public final void a(ClickableSpan clickableSpan) {
                byte b32 = b2;
                zob zobVar = this.b;
                switch (b32) {
                    case 0:
                        if (clickableSpan != null) {
                            try {
                                zobVar.performHapticFeedback(0, 1);
                            } catch (Exception unused) {
                            }
                            clickableSpan.onClick(zobVar.a);
                            break;
                        }
                        break;
                    case 1:
                        if (clickableSpan != null) {
                            try {
                                zobVar.performHapticFeedback(0, 1);
                            } catch (Exception unused2) {
                            }
                            clickableSpan.onClick(zobVar.b);
                            break;
                        }
                        break;
                    default:
                        if (clickableSpan != null) {
                            try {
                                zobVar.performHapticFeedback(0, 1);
                            } catch (Exception unused3) {
                            }
                            clickableSpan.onClick(zobVar.b);
                            break;
                        }
                        break;
                }
            }
        });
        if (z2) {
            setMinimumHeight(hl.M(60.0f));
        } else {
            yobVar.setLines(1);
            yobVar.setSingleLine(true);
        }
        yobVar.setTextSize(1, 13.0f);
        yobVar.setGravity(xd6.a0 ? 5 : 3);
        yobVar.setImportantForAccessibility(2);
        yobVar.setEllipsize(truncateAt);
        yobVar.setPadding(0, hl.M(1.0f), 0, hl.M(6.0f));
        boolean z4 = xd6.a0;
        if (z) {
            int i2 = (z4 ? 5 : 3) | 80;
            float f2 = i;
            addView(yobVar, rwe.d(-1, -2.0f, i2, f2, 32.0f, f2, 4.0f));
        } else {
            int i3 = z4 ? 5 : 3;
            float f3 = i;
            addView(yobVar, rwe.d(-1, -2.0f, i3, f3, 32.0f, f3, 4.0f));
        }
        yob yobVar2 = new yob(this, context, trbVar, (byte) 1);
        this.c = yobVar2;
        yobVar2.setOnLinkLongPressListener(new u86(this) { // from class: xob
            public final /* synthetic */ zob b;

            {
                this.b = this;
            }

            @Override // u86
            public final void a(ClickableSpan clickableSpan) {
                byte b32 = b3;
                zob zobVar = this.b;
                switch (b32) {
                    case 0:
                        if (clickableSpan != null) {
                            try {
                                zobVar.performHapticFeedback(0, 1);
                            } catch (Exception unused) {
                            }
                            clickableSpan.onClick(zobVar.a);
                            break;
                        }
                        break;
                    case 1:
                        if (clickableSpan != null) {
                            try {
                                zobVar.performHapticFeedback(0, 1);
                            } catch (Exception unused2) {
                            }
                            clickableSpan.onClick(zobVar.b);
                            break;
                        }
                        break;
                    default:
                        if (clickableSpan != null) {
                            try {
                                zobVar.performHapticFeedback(0, 1);
                            } catch (Exception unused3) {
                            }
                            clickableSpan.onClick(zobVar.b);
                            break;
                        }
                        break;
                }
            }
        });
        this.h = z3;
        if (z3) {
            setMinimumHeight(hl.M(60.0f));
        } else {
            yobVar2.setLines(1);
            yobVar2.setSingleLine(true);
        }
        yobVar2.setTextSize(1, 13.0f);
        yobVar2.setGravity(xd6.a0 ? 3 : 5);
        yobVar2.setImportantForAccessibility(2);
        yobVar2.setEllipsize(truncateAt);
        yobVar2.setPadding(0, hl.M(1.0f), 0, hl.M(6.0f));
        boolean z5 = xd6.a0;
        if (z) {
            float f4 = i;
            addView(yobVar2, rwe.d(-1, -2.0f, (z5 ? 5 : 3) | 80, f4, 32.0f, f4, 4.0f));
        } else {
            float f5 = i;
            addView(yobVar2, rwe.d(-1, -2.0f, z5 ? 5 : 3, f5, 32.0f, f5, 4.0f));
        }
        updateColors();
        ImageView imageView = new ImageView(context);
        this.d = imageView;
        imageView.setImportantForAccessibility(2);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        addView(imageView, rwe.i(48.0f, 48.0f, 8388629, 0.0f, 0.0f, 12.0f, 0.0f));
    }

    public final void b(Drawable drawable, String str) {
        ((ViewGroup.MarginLayoutParams) this.b.getLayoutParams()).rightMargin = (xd6.a0 || drawable == null) ? hl.M(23.0f) : hl.M(58.0f);
        ImageView imageView = this.d;
        imageView.setImageDrawable(drawable);
        imageView.setFocusable(drawable != null);
        imageView.setContentDescription(str);
        if (drawable == null) {
            imageView.setBackground(null);
            imageView.setImportantForAccessibility(2);
        } else {
            int M = hl.M(48.0f);
            int i = xrb.i6;
            trb trbVar = this.n;
            hf0 h0 = xrb.h0(M, 0, xrb.v0(i, trbVar));
            rsb M2 = vsb.M(i);
            imageView.setBackground(h0);
            vsb.j(imageView, h0, null, M2, trbVar);
            imageView.setImportantForAccessibility(1);
        }
        int M3 = hl.M(23.0f) + (drawable != null ? hl.M(48.0f) : 0);
        boolean z = xd6.a0;
        nta ntaVar = this.a;
        if (z) {
            ((ViewGroup.MarginLayoutParams) ntaVar.getLayoutParams()).leftMargin = M3;
        } else {
            ((ViewGroup.MarginLayoutParams) ntaVar.getLayoutParams()).rightMargin = M3;
        }
        ntaVar.requestLayout();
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
        yob yobVar = this.c;
        yobVar.setVisibility(0);
        yobVar.setText(str2);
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
            trb trbVar = this.n;
            Paint d = trbVar != null ? trbVar.d("paintDivider") : xrb.j0;
            if (d == null) {
                d = xrb.j0;
            }
            canvas.drawLine(xd6.a0 ? 0.0f : hl.M(20.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (xd6.a0 ? hl.M(20.0f) : 0), getMeasuredHeight() - 1, d);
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
            i2 = View.MeasureSpec.makeMeasureSpec(hl.M(60.0f) + (this.e ? 1 : 0), TLObject.FLAG_30);
        }
        super.onMeasure(makeMeasureSpec, i2);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int x = (int) motionEvent.getX();
        yob yobVar = this.b;
        boolean z = yobVar.b(x - yobVar.getLeft(), ((int) motionEvent.getY()) - yobVar.getTop()) != null;
        if (!z) {
            int x2 = (int) motionEvent.getX();
            nta ntaVar = this.a;
            z = ntaVar.a(x2 - ntaVar.getLeft(), ((int) motionEvent.getY()) - ntaVar.getTop()) != null;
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

    @Override // qrb
    public final void updateColors() {
        int i = xrb.Xc;
        trb trbVar = this.n;
        int a = a(xrb.v0(i, trbVar));
        nta ntaVar = this.a;
        ntaVar.setLinkTextColor(a);
        ntaVar.setTextColor(xrb.v0(xrb.G6, trbVar));
        ntaVar.invalidate();
        int a2 = a(xrb.v0(i, trbVar));
        yob yobVar = this.b;
        yobVar.setLinkTextColor(a2);
        int i2 = xrb.z6;
        yobVar.setTextColor(xrb.v0(i2, trbVar));
        this.c.setTextColor(xrb.v0(i2, trbVar));
        yobVar.invalidate();
    }

    public int a(int i) {
        return i;
    }

    @Override // qrb
    public final void addColorKeys(HashSet hashSet) {
    }

    public zob(trb trbVar, Context context, boolean z) {
        this(23, trbVar, context, z, false);
    }
}
