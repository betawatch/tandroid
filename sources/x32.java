// default package

import android.graphics.Typeface;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.ViewGroup;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class x32 extends GestureDetector.SimpleOnGestureListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ ViewGroup c;

    public /* synthetic */ x32(ViewGroup viewGroup, int i, byte b) {
        this.a = b;
        this.c = viewGroup;
        this.b = i;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onDown(MotionEvent motionEvent) {
        switch (this.a) {
            case 1:
                t73 t73Var = (t73) this.c;
                q73 q73Var = t73Var.r;
                if (t73Var.n) {
                    t73Var.removeCallbacks(q73Var);
                }
                t73Var.n = true;
                t73Var.postDelayed(q73Var, 200L);
                t73Var.h.run();
                return true;
            case 2:
                return true;
            default:
                return super.onDown(motionEvent);
        }
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        vw0 vw0Var;
        byte b = this.a;
        ViewGroup viewGroup = this.c;
        switch (b) {
            case 0:
                z32 z32Var = (z32) viewGroup;
                if (z32Var.d || !z32Var.N) {
                    return false;
                }
                if (z32Var.K && !z32Var.M) {
                    return false;
                }
                if (z32Var.O && !z32Var.b(false)) {
                    return false;
                }
                float x = motionEvent.getX();
                float y = motionEvent.getY();
                float x2 = motionEvent2.getX();
                float y2 = motionEvent2.getY();
                Typeface typeface = bm.a;
                float f3 = x2 - x;
                float f4 = y2 - y;
                float sqrt = (float) Math.sqrt((f4 * f4) + (f3 * f3));
                float eventTime = motionEvent2.getEventTime() - motionEvent.getEventTime();
                if (f2 >= bm.M(650.0f) && ((sqrt > bm.M(200.0f) || eventTime > 250.0f) && ((vw0Var = z32Var.y) == null || vw0Var.getScrollY() == 0))) {
                    z32Var.x = true;
                    float f5 = z32Var.r;
                    if (f5 < z32Var.I && !z32Var.K) {
                        z32Var.d(0.0f);
                    } else if (z32Var.K && z32Var.M && (z32Var.R == (-z32Var.f) + z32Var.e || (f5 <= (-r7) && f2 < bm.M(1200.0f)))) {
                        z32Var.d((-z32Var.f) + z32Var.e);
                    } else {
                        y32 y32Var = z32Var.G;
                        if (y32Var != null) {
                            y32Var.e(false);
                        }
                    }
                } else {
                    if (f2 > -700.0f) {
                        return false;
                    }
                    float f6 = z32Var.r;
                    float f7 = (-z32Var.f) + z32Var.e;
                    if (f6 <= f7) {
                        return false;
                    }
                    z32Var.x = true;
                    z32Var.d(f7);
                }
                return true;
            case 1:
            default:
                return super.onFling(motionEvent, motionEvent2, f, f2);
            case 2:
                hr8 hr8Var = (hr8) viewGroup;
                if (!hr8Var.f && !hr8Var.h && f >= 600.0f) {
                    hr8Var.e = false;
                    hr8Var.h = false;
                    hr8Var.a(0.0f, f / 6000.0f);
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
        vw0 vw0Var;
        MotionEvent motionEvent3;
        byte b = this.a;
        int i = this.b;
        ViewGroup viewGroup = this.c;
        int i2 = 0;
        switch (b) {
            case 0:
                z32 z32Var = (z32) viewGroup;
                if (z32Var.T) {
                    f3 = f2;
                } else {
                    float f4 = z32Var.S + f2;
                    z32Var.S = f4;
                    float abs = Math.abs(f4);
                    float f5 = z32Var.U;
                    if (abs > f5) {
                        z32Var.T = true;
                        float f6 = z32Var.S;
                        f3 = f6 > 0.0f ? f6 - f5 : f6 + f5;
                    } else {
                        f3 = 0.0f;
                    }
                }
                if (!z32Var.c && !z32Var.d && z32Var.N && (!z32Var.O || z32Var.r != (-z32Var.f) + z32Var.e || z32Var.b(false))) {
                    if (((Boolean) z32Var.J.h(null)).booleanValue() && z32Var.r == (-z32Var.f) + z32Var.e) {
                        z32Var.d = true;
                    } else {
                        float f7 = i;
                        if (Math.abs(f3) >= f7 && Math.abs(f3) * 1.5f >= Math.abs(f) && (z32Var.r != (-z32Var.f) + z32Var.e || (vw0Var = z32Var.y) == null || (f3 < 0.0f && vw0Var.getScrollY() == 0))) {
                            z32Var.c = true;
                            MotionEvent obtain = MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0);
                            while (i2 < z32Var.getChildCount()) {
                                z32Var.getChildAt(i2).dispatchTouchEvent(obtain);
                                i2++;
                            }
                            obtain.recycle();
                            return true;
                        }
                        vw0 vw0Var2 = z32Var.y;
                        if (vw0Var2 != null) {
                            break;
                        }
                        if (Math.abs(f) >= f7) {
                            break;
                        }
                    }
                }
                if (z32Var.c) {
                    if (f3 < 0.0f) {
                        float f8 = z32Var.r;
                        if (f8 > (-z32Var.f) + z32Var.e) {
                            z32Var.r = f8 - f3;
                        } else {
                            if (z32Var.y != null) {
                                float scrollY = r5.getScrollY() + f3;
                                z32Var.y.setScrollY((int) r2f.a(scrollY, 0.0f, Math.max(r1.getContentHeight(), z32Var.y.getHeight()) - z32Var.e));
                                if (scrollY < 0.0f) {
                                    z32Var.r -= scrollY;
                                }
                            } else {
                                z32Var.r = f8 - f3;
                            }
                        }
                    } else if (f3 > 0.0f) {
                        float f9 = z32Var.r - f3;
                        z32Var.r = f9;
                        if (z32Var.y != null && f9 < (-z32Var.f) + z32Var.e) {
                            float scrollY2 = r1.getScrollY() - ((z32Var.r + z32Var.f) - z32Var.e);
                            z32Var.y.setScrollY((int) r2f.a(scrollY2, 0.0f, Math.max(r3.getContentHeight(), z32Var.y.getHeight()) - z32Var.e));
                        }
                    }
                    float a = r2f.a(z32Var.r, (-z32Var.f) + z32Var.e, (z32Var.getHeight() - z32Var.f) + z32Var.e);
                    z32Var.r = a;
                    if (z32Var.K && !z32Var.M) {
                        z32Var.r = Math.min(a, (-z32Var.f) + z32Var.e);
                    }
                    z32Var.c();
                }
                return true;
            case 1:
                t73 t73Var = (t73) viewGroup;
                if (t73Var.n || t73Var.f) {
                    float f10 = i;
                    if (Math.abs(f) >= f10 || Math.abs(f2) >= f10) {
                        t73Var.n = false;
                        t73Var.f = false;
                        t73Var.removeCallbacks(t73Var.r);
                        t73Var.removeCallbacks(t73Var.h);
                    }
                }
                return false;
            default:
                hr8 hr8Var = (hr8) viewGroup;
                if (hr8Var.e || hr8Var.h) {
                    motionEvent3 = motionEvent2;
                } else {
                    if (hr8Var.E || hr8Var.b != 1.0f || f > (-i) || Math.abs(f) < Math.abs(1.5f * f2)) {
                        motionEvent3 = motionEvent2;
                    } else {
                        motionEvent3 = motionEvent2;
                        if (!hr8Var.d(hr8Var.getChildAt(hr8Var.b > 0.5f ? 1 : 0), motionEvent3)) {
                            hr8Var.e = true;
                            MotionEvent obtain2 = MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0);
                            while (i2 < hr8Var.getChildCount()) {
                                hr8Var.getChildAt(i2).dispatchTouchEvent(obtain2);
                                i2++;
                            }
                            obtain2.recycle();
                        }
                    }
                    hr8Var.h = true;
                }
                if (hr8Var.e) {
                    hr8Var.c = -1.0f;
                    hr8Var.b = 1.0f - Math.max(0.0f, Math.min(1.0f, (motionEvent3.getX() - motionEvent.getX()) / hr8Var.getWidth()));
                    hr8Var.c(true);
                }
                return hr8Var.e;
        }
    }
}
