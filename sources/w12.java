// default package

import android.graphics.Typeface;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.ViewGroup;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class w12 extends GestureDetector.SimpleOnGestureListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ ViewGroup c;

    public /* synthetic */ w12(ViewGroup viewGroup, int i, byte b) {
        this.a = b;
        this.c = viewGroup;
        this.b = i;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onDown(MotionEvent motionEvent) {
        switch (this.a) {
            case 1:
                o43 o43Var = (o43) this.c;
                l43 l43Var = o43Var.r;
                if (o43Var.n) {
                    o43Var.removeCallbacks(l43Var);
                }
                o43Var.n = true;
                o43Var.postDelayed(l43Var, 200L);
                o43Var.h.run();
                return true;
            case 2:
                return true;
            default:
                return super.onDown(motionEvent);
        }
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        ow0 ow0Var;
        byte b = this.a;
        ViewGroup viewGroup = this.c;
        switch (b) {
            case 0:
                y12 y12Var = (y12) viewGroup;
                if (y12Var.d || !y12Var.Q) {
                    return false;
                }
                if (y12Var.N && !y12Var.P) {
                    return false;
                }
                if (y12Var.R && !y12Var.b(false)) {
                    return false;
                }
                float x = motionEvent.getX();
                float y = motionEvent.getY();
                float x2 = motionEvent2.getX();
                float y2 = motionEvent2.getY();
                Typeface typeface = pm.a;
                float f3 = x2 - x;
                float f4 = y2 - y;
                float sqrt = (float) Math.sqrt((f4 * f4) + (f3 * f3));
                float eventTime = motionEvent2.getEventTime() - motionEvent.getEventTime();
                if (f2 >= pm.M(650.0f) && ((sqrt > pm.M(200.0f) || eventTime > 250.0f) && ((ow0Var = y12Var.y) == null || ow0Var.getScrollY() == 0))) {
                    y12Var.x = true;
                    float f5 = y12Var.r;
                    if (f5 < y12Var.L && !y12Var.N) {
                        y12Var.d(0.0f);
                    } else if (y12Var.N && y12Var.P && (y12Var.U == (-y12Var.f) + y12Var.e || (f5 <= (-r7) && f2 < pm.M(1200.0f)))) {
                        y12Var.d((-y12Var.f) + y12Var.e);
                    } else {
                        x12 x12Var = y12Var.J;
                        if (x12Var != null) {
                            x12Var.d(false);
                        }
                    }
                } else {
                    if (f2 > -700.0f) {
                        return false;
                    }
                    float f6 = y12Var.r;
                    float f7 = (-y12Var.f) + y12Var.e;
                    if (f6 <= f7) {
                        return false;
                    }
                    y12Var.x = true;
                    y12Var.d(f7);
                }
                return true;
            case 1:
            default:
                return super.onFling(motionEvent, motionEvent2, f, f2);
            case 2:
                ol8 ol8Var = (ol8) viewGroup;
                if (!ol8Var.f && !ol8Var.h && f >= 600.0f) {
                    ol8Var.e = false;
                    ol8Var.h = false;
                    ol8Var.a(0.0f, f / 6000.0f);
                }
                return false;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:91:0x0195, code lost:
    
        if (r6.canScrollHorizontally(r19 >= 0.0f ? 1 : -1) == false) goto L97;
     */
    /* JADX WARN: Code restructure failed: missing block: B:92:0x01ac, code lost:
    
        r0.d = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:97:0x01aa, code lost:
    
        if ((java.lang.Math.abs(r19) * 1.5f) >= java.lang.Math.abs(r1)) goto L101;
     */
    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        float f3;
        ow0 ow0Var;
        MotionEvent motionEvent3;
        byte b = this.a;
        int i = this.b;
        ViewGroup viewGroup = this.c;
        int i2 = 0;
        switch (b) {
            case 0:
                y12 y12Var = (y12) viewGroup;
                if (y12Var.W) {
                    f3 = f2;
                } else {
                    float f4 = y12Var.V + f2;
                    y12Var.V = f4;
                    float abs = Math.abs(f4);
                    float f5 = y12Var.a0;
                    if (abs > f5) {
                        y12Var.W = true;
                        float f6 = y12Var.V;
                        f3 = f6 > 0.0f ? f6 - f5 : f6 + f5;
                    } else {
                        f3 = 0.0f;
                    }
                }
                if (!y12Var.c && !y12Var.d && y12Var.Q && (!y12Var.R || y12Var.r != (-y12Var.f) + y12Var.e || y12Var.b(false))) {
                    if (((Boolean) y12Var.M.j(null)).booleanValue() && y12Var.r == (-y12Var.f) + y12Var.e) {
                        y12Var.d = true;
                    } else {
                        float f7 = i;
                        if (Math.abs(f3) >= f7 && Math.abs(f3) * 1.5f >= Math.abs(f) && (y12Var.r != (-y12Var.f) + y12Var.e || (ow0Var = y12Var.y) == null || (f3 < 0.0f && ow0Var.getScrollY() == 0))) {
                            y12Var.c = true;
                            MotionEvent obtain = MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0);
                            while (i2 < y12Var.getChildCount()) {
                                y12Var.getChildAt(i2).dispatchTouchEvent(obtain);
                                i2++;
                            }
                            obtain.recycle();
                            return true;
                        }
                        ow0 ow0Var2 = y12Var.y;
                        if (ow0Var2 != null) {
                            break;
                        }
                        if (Math.abs(f) >= f7) {
                            break;
                        }
                    }
                }
                if (y12Var.c) {
                    if (f3 < 0.0f) {
                        float f8 = y12Var.r;
                        if (f8 > (-y12Var.f) + y12Var.e) {
                            y12Var.r = f8 - f3;
                        } else {
                            if (y12Var.y != null) {
                                float scrollY = r5.getScrollY() + f3;
                                y12Var.y.setScrollY((int) s3i.a(scrollY, 0.0f, Math.max(r1.getContentHeight(), y12Var.y.getHeight()) - y12Var.e));
                                if (scrollY < 0.0f) {
                                    y12Var.r -= scrollY;
                                }
                            } else {
                                y12Var.r = f8 - f3;
                            }
                        }
                    } else if (f3 > 0.0f) {
                        float f9 = y12Var.r - f3;
                        y12Var.r = f9;
                        if (y12Var.y != null && f9 < (-y12Var.f) + y12Var.e) {
                            float scrollY2 = r1.getScrollY() - ((y12Var.r + y12Var.f) - y12Var.e);
                            y12Var.y.setScrollY((int) s3i.a(scrollY2, 0.0f, Math.max(r3.getContentHeight(), y12Var.y.getHeight()) - y12Var.e));
                        }
                    }
                    float a = s3i.a(y12Var.r, (-y12Var.f) + y12Var.e, (y12Var.getHeight() - y12Var.f) + y12Var.e);
                    y12Var.r = a;
                    if (y12Var.N && !y12Var.P) {
                        y12Var.r = Math.min(a, (-y12Var.f) + y12Var.e);
                    }
                    y12Var.c();
                }
                return true;
            case 1:
                o43 o43Var = (o43) viewGroup;
                if (o43Var.n || o43Var.f) {
                    float f10 = i;
                    if (Math.abs(f) >= f10 || Math.abs(f2) >= f10) {
                        o43Var.n = false;
                        o43Var.f = false;
                        o43Var.removeCallbacks(o43Var.r);
                        o43Var.removeCallbacks(o43Var.h);
                    }
                }
                return false;
            default:
                ol8 ol8Var = (ol8) viewGroup;
                if (ol8Var.e || ol8Var.h) {
                    motionEvent3 = motionEvent2;
                } else {
                    if (ol8Var.H || ol8Var.b != 1.0f || f > (-i) || Math.abs(f) < Math.abs(1.5f * f2)) {
                        motionEvent3 = motionEvent2;
                    } else {
                        motionEvent3 = motionEvent2;
                        if (!ol8Var.d(ol8Var.getChildAt(ol8Var.b > 0.5f ? 1 : 0), motionEvent3)) {
                            ol8Var.e = true;
                            MotionEvent obtain2 = MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0);
                            while (i2 < ol8Var.getChildCount()) {
                                ol8Var.getChildAt(i2).dispatchTouchEvent(obtain2);
                                i2++;
                            }
                            obtain2.recycle();
                        }
                    }
                    ol8Var.h = true;
                }
                if (ol8Var.e) {
                    ol8Var.c = -1.0f;
                    ol8Var.b = 1.0f - Math.max(0.0f, Math.min(1.0f, (motionEvent3.getX() - motionEvent.getX()) / ol8Var.getWidth()));
                    ol8Var.c(true);
                }
                return ol8Var.e;
        }
    }
}
