// default package

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final class vdb extends View {
    public int a;
    public int b;
    public final Matrix c;
    public final Paint[] d;
    public final mm e;
    public boolean f;
    public int h;
    public final Drawable[] n;
    public final float[] r;
    public boolean s;
    public final Paint w;
    private final Path x;
    public final w41 y;

    public vdb(Context context) {
        super(context);
        this.c = new Matrix();
        this.d = new Paint[]{new Paint(1), new Paint(1)};
        this.e = new mm(this, 0L, 260L, v43.h);
        this.n = new Drawable[2];
        this.r = new float[2];
        Paint paint = new Paint(1);
        this.w = paint;
        this.x = new Path();
        this.y = new w41(this, 0.6f, 5.0f);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setStrokeJoin(Paint.Join.ROUND);
        paint.setColor(-1);
    }

    public final void a(boolean z, y9b y9bVar, boolean z2) {
        sdb sdbVar;
        this.s = z;
        this.f = true;
        if (y9bVar == null || (sdbVar = y9bVar.c.E0) == null) {
            this.f = false;
        } else {
            int i = sdbVar.a;
            mm mmVar = this.e;
            if (i == 1) {
                c(15.0f, R.drawable.msg_stories_closefriends);
                d(-7808710, -13781445);
                mmVar.f(z2, !z2);
            } else if (i == 2) {
                c(17.33f, R.drawable.msg_folders_private);
                d(-3905294, -6923014);
                mmVar.f(z2, !z2);
            } else if (i == 3) {
                c(17.33f, R.drawable.msg_folders_groups);
                d(-18621, -618956);
                mmVar.f(z2, !z2);
            } else if (z) {
                c(17.33f, R.drawable.msg_folders_channels);
                d(-15292942, -15630089);
                mmVar.f(z2, !z2);
            } else {
                this.f = false;
            }
        }
        setVisibility(this.f ? 0 : 8);
        invalidate();
    }

    public final void b(boolean z, TL_stories.StoryItem storyItem, boolean z2) {
        this.s = z;
        this.f = true;
        if (storyItem == null) {
            this.f = false;
        } else {
            boolean z3 = storyItem.close_friends;
            mm mmVar = this.e;
            if (z3) {
                c(15.0f, R.drawable.msg_stories_closefriends);
                d(-7808710, -13781445);
                mmVar.f(z2, true);
            } else if (storyItem.contacts) {
                c(17.33f, R.drawable.msg_folders_private);
                d(-3905294, -6923014);
                mmVar.f(z2, true);
            } else {
                if (!storyItem.selected_contacts) {
                    if (z) {
                        ArrayList<TLRPC.PrivacyRule> arrayList = storyItem.privacy;
                        if (arrayList != null && !arrayList.isEmpty()) {
                            c(17.33f, R.drawable.msg_folders_channels);
                            d(-15292942, -15630089);
                            mmVar.f(z2, true);
                        }
                    } else {
                        this.f = false;
                    }
                }
                c(17.33f, R.drawable.msg_folders_groups);
                d(-18621, -618956);
                mmVar.f(z2, true);
            }
        }
        setVisibility(this.f ? 0 : 8);
        invalidate();
    }

    public final void c(float f, int i) {
        if (i == R.drawable.msg_stories_closefriends) {
            setContentDescription(xd6.M0(2131744178, null));
        } else if (i == R.drawable.msg_folders_private) {
            setContentDescription(xd6.M0(2131744176, null));
        } else if (i == R.drawable.msg_folders_groups) {
            setContentDescription(xd6.M0(2131744166, null));
        } else if (i == R.drawable.msg_folders_channels) {
            setContentDescription(xd6.M0(2131744174, null));
        }
        Drawable[] drawableArr = this.n;
        Drawable drawable = drawableArr[0];
        drawableArr[1] = drawable;
        float[] fArr = this.r;
        fArr[1] = fArr[0];
        if (drawable == null || i != this.h) {
            Resources resources = getContext().getResources();
            this.h = i;
            drawableArr[0] = resources.getDrawable(i).mutate();
            drawableArr[0].setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
            fArr[0] = hl.O(f);
            invalidate();
        }
    }

    public final void d(int i, int i2) {
        Paint[] paintArr = this.d;
        paintArr[1].setShader(paintArr[0].getShader());
        if (this.a == i && this.b == i2) {
            return;
        }
        float M = hl.M(23.0f);
        this.a = i;
        this.b = i2;
        LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, 0.0f, M, new int[]{i, i2}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP);
        Matrix matrix = this.c;
        matrix.reset();
        matrix.postTranslate(0.0f, hl.M(8.0f));
        linearGradient.setLocalMatrix(matrix);
        paintArr[0].setShader(linearGradient);
        invalidate();
    }

    public float getCenterX() {
        return (getWidth() / 2.0f) + getX() + (this.s ? 0 : hl.M(14.0f));
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float f;
        char c;
        float f2;
        if (this.f) {
            float O = this.s ? 0.0f : hl.O(7.0f);
            float O2 = this.s ? hl.O(43.0f) : hl.O(23.66f);
            float O3 = hl.O(23.66f);
            RectF rectF = hl.P;
            rectF.set(dp1.z(getWidth(), O2, 2.0f, O), (getHeight() - O3) / 2.0f, se4.e(getWidth(), O2, 2.0f, O), (getHeight() + O3) / 2.0f);
            float a = this.y.a(0.075f);
            canvas.save();
            canvas.scale(a, a, rectF.centerX(), rectF.centerY());
            float e = this.e.e(false, 0.0f);
            Paint[] paintArr = this.d;
            if (e > 0.0f) {
                paintArr[1].setAlpha(lq7.d4);
                canvas.drawRoundRect(rectF, hl.M(12.0f), hl.M(12.0f), paintArr[1]);
            }
            if (e < 1.0f) {
                paintArr[0].setAlpha((int) ((1.0f - e) * 255.0f));
                canvas.drawRoundRect(rectF, hl.M(12.0f), hl.M(12.0f), paintArr[0]);
            }
            float abs = Math.abs(e - 0.5f) + 0.5f;
            Drawable[] drawableArr = this.n;
            Drawable drawable = drawableArr[1];
            float[] fArr = this.r;
            if (drawable == null || e <= 0.5f) {
                f = 0.5f;
                c = 0;
                f2 = 12.0f;
            } else {
                float O4 = this.s ? hl.O(14.66f) + rectF.left : rectF.centerX();
                Drawable drawable2 = drawableArr[1];
                int x = (int) jl9.x(fArr[1], 2.0f, abs, O4);
                float centerY = rectF.centerY();
                float f3 = (fArr[1] / 2.0f) * abs;
                f = 0.5f;
                c = 0;
                f2 = 12.0f;
                drawable2.setBounds(x, (int) (centerY - f3), (int) (f3 + O4), (int) b00.B(fArr[1], 2.0f, abs, rectF.centerY()));
                drawableArr[1].draw(canvas);
            }
            if (drawableArr[c] != null && e <= f) {
                float O5 = this.s ? hl.O(14.66f) + rectF.left : rectF.centerX();
                Drawable drawable3 = drawableArr[c];
                int x2 = (int) jl9.x(fArr[c], 2.0f, abs, O5);
                float centerY2 = rectF.centerY();
                float f4 = (fArr[c] / 2.0f) * abs;
                drawable3.setBounds(x2, (int) (centerY2 - f4), (int) (f4 + O5), (int) b00.B(fArr[c], 2.0f, abs, rectF.centerY()));
                drawableArr[c].draw(canvas);
            }
            if (this.s) {
                this.x.rewind();
                this.x.moveTo(rectF.right - hl.O(15.66f), rectF.centerY() - hl.O(1.33f));
                this.x.lineTo(rectF.right - hl.O(f2), hl.O(2.33f) + rectF.centerY());
                this.x.lineTo(rectF.right - hl.O(8.16f), rectF.centerY() - hl.O(1.33f));
                float O6 = hl.O(1.33f);
                Paint paint = this.w;
                paint.setStrokeWidth(O6);
                canvas.drawPath(this.x, paint);
            }
            canvas.restore();
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(hl.M(60.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(hl.M(40.0f), TLObject.FLAG_30));
    }

    @Override // android.view.View
    public void setPressed(boolean z) {
        super.setPressed(z);
        this.y.c(z);
    }
}
