// default package

import android.media.SoundPool;
import android.os.PowerManager;
import android.os.SystemClock;
import android.util.Pair;
import android.util.SparseArray;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Iterator;
import java.util.Map;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class wr7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ is7 b;

    public /* synthetic */ wr7(is7 is7Var, byte b) {
        this.a = b;
        this.b = is7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        boolean z = false;
        boolean z2 = false;
        final byte b2 = 1;
        is7 is7Var = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = is7Var.a;
                ArrayList arrayList2 = new ArrayList();
                for (int i = 0; i < arrayList.size(); i++) {
                    n57 n57Var = (n57) arrayList.get(i);
                    long E0 = n57.E0(n57Var.k);
                    a9c a9cVar = n57Var.k;
                    if ((!a9cVar.mentioned || !(a9cVar.action instanceof mbc)) && !pth.B(E0) && (n57Var.k.peer_id.channel_id == 0 || n57Var.N4())) {
                        arrayList2.add(0, n57Var);
                    }
                }
                if (!arrayList2.isEmpty() && !pm.r2(false) && !yda.A) {
                    pm.h3(new yr7(is7Var, arrayList2, z2 ? 1 : 0));
                    break;
                }
                break;
            case 1:
                int i2 = Calendar.getInstance().get(11);
                if (i2 < 11 || i2 > 22) {
                    is7Var.W();
                    break;
                } else {
                    is7.p0.b(is7Var.h0, null);
                    is7Var.e0(true);
                    break;
                }
                break;
            case 2:
                is7Var.C();
                break;
            case 3:
                try {
                    if (Math.abs(SystemClock.elapsedRealtime() - is7Var.a0) > 100) {
                        is7Var.a0 = SystemClock.elapsedRealtime();
                        if (is7Var.b0 == null) {
                            SoundPool soundPool = new SoundPool(3, 1, 0);
                            is7Var.b0 = soundPool;
                            final boolean z3 = z ? 1 : 0;
                            soundPool.setOnLoadCompleteListener(new SoundPool.OnLoadCompleteListener() { // from class: es7
                                @Override // android.media.SoundPool.OnLoadCompleteListener
                                public final void onLoadComplete(SoundPool soundPool2, int i3, int i4) {
                                    switch (z3) {
                                        case 0:
                                            if (i4 == 0) {
                                                try {
                                                    soundPool2.play(i3, 1.0f, 1.0f, 1, 0, 1.0f);
                                                    break;
                                                } catch (Exception e) {
                                                    xc4.g(e, true);
                                                    return;
                                                }
                                            }
                                            break;
                                        default:
                                            if (i4 == 0) {
                                                try {
                                                    soundPool2.play(i3, 1.0f, 1.0f, 1, 0, 1.0f);
                                                    break;
                                                } catch (Exception e2) {
                                                    xc4.g(e2, true);
                                                }
                                            }
                                            break;
                                    }
                                }
                            });
                        }
                        int i3 = is7Var.d0;
                        if (i3 == 0 && !is7Var.f0) {
                            is7Var.f0 = true;
                            i3 = is7Var.b0.load(a.b, R.raw.sound_out, 1);
                            is7Var.d0 = i3;
                        }
                        int i4 = i3;
                        if (i4 != 0) {
                            try {
                                is7Var.b0.play(i4, 1.0f, 1.0f, 1, 0, 1.0f);
                                break;
                            } catch (Exception e) {
                                xc4.g(e, true);
                                return;
                            }
                        }
                    }
                } catch (Exception e2) {
                    xc4.g(e2, true);
                    return;
                }
                break;
            case 4:
                is7Var.e0(false);
                break;
            case 5:
                is7Var.getClass();
                if (Math.abs(SystemClock.elapsedRealtime()) > 500) {
                    try {
                        if (is7Var.b0 == null) {
                            SoundPool soundPool2 = new SoundPool(3, 1, 0);
                            is7Var.b0 = soundPool2;
                            soundPool2.setOnLoadCompleteListener(new SoundPool.OnLoadCompleteListener() { // from class: es7
                                @Override // android.media.SoundPool.OnLoadCompleteListener
                                public final void onLoadComplete(SoundPool soundPool22, int i32, int i42) {
                                    switch (b2) {
                                        case 0:
                                            if (i42 == 0) {
                                                try {
                                                    soundPool22.play(i32, 1.0f, 1.0f, 1, 0, 1.0f);
                                                    break;
                                                } catch (Exception e3) {
                                                    xc4.g(e3, true);
                                                    return;
                                                }
                                            }
                                            break;
                                        default:
                                            if (i42 == 0) {
                                                try {
                                                    soundPool22.play(i32, 1.0f, 1.0f, 1, 0, 1.0f);
                                                    break;
                                                } catch (Exception e22) {
                                                    xc4.g(e22, true);
                                                }
                                            }
                                            break;
                                    }
                                }
                            });
                        }
                        int i5 = is7Var.c0;
                        if (i5 == 0 && !is7Var.e0) {
                            is7Var.e0 = true;
                            i5 = is7Var.b0.load(a.b, R.raw.sound_in, 1);
                            is7Var.c0 = i5;
                        }
                        int i6 = i5;
                        if (i6 != 0) {
                            try {
                                is7Var.b0.play(i6, 1.0f, 1.0f, 1, 0, 1.0f);
                                break;
                            } catch (Exception e3) {
                                xc4.g(e3, true);
                                return;
                            }
                        }
                    } catch (Exception e4) {
                        xc4.g(e4, true);
                        return;
                    }
                }
                break;
            case 6:
                xj6 xj6Var = is7Var.c;
                ArrayList arrayList3 = is7Var.a;
                int i7 = 0;
                boolean z4 = false;
                while (i7 < arrayList3.size()) {
                    n57 n57Var2 = (n57) arrayList3.get(i7);
                    if (n57Var2 != null && n57Var2.J) {
                        arrayList3.remove(i7);
                        i7--;
                        SparseArray sparseArray = (SparseArray) xj6Var.f(n57.E0(n57Var2.k));
                        if (sparseArray != null) {
                            sparseArray.remove(n57Var2.j1());
                            if (sparseArray.size() <= 0) {
                                xj6Var.l(n57.E0(n57Var2.k));
                            }
                        }
                        z4 = true;
                    }
                    i7++;
                    z4 = z4;
                }
                hg7 messagesStorage = is7Var.getMessagesStorage();
                messagesStorage.a.b(new de7(messagesStorage, (byte) 18));
                if (z4) {
                    is7Var.e0(false);
                    break;
                }
                break;
            case 7:
                is7Var.D();
                break;
            case 8:
                ArrayList arrayList4 = is7Var.H;
                boolean isEmpty = arrayList4.isEmpty();
                arrayList4.clear();
                is7Var.I.b();
                hg7 messagesStorage2 = is7Var.getMessagesStorage();
                messagesStorage2.a.b(new de7(messagesStorage2, (byte) 17));
                if (!isEmpty) {
                    is7Var.e0(false);
                    break;
                }
                break;
            case 9:
                xj6 xj6Var2 = is7Var.h;
                is7.p0.b(is7Var.h0, null);
                is7Var.n.b();
                for (int i8 = 0; i8 < xj6Var2.m(); i8++) {
                    is7.p0.b(((Integer) xj6Var2.n(i8)).intValue(), null);
                }
                xj6Var2.b();
                break;
            case 10:
                is7Var.X(is7Var.v());
                break;
            case 11:
                ArrayList arrayList5 = is7Var.H;
                long currentTimeMillis = System.currentTimeMillis();
                int i9 = 0;
                boolean z5 = false;
                while (i9 < arrayList5.size()) {
                    hs7 hs7Var = (hs7) arrayList5.get(i9);
                    Iterator it = hs7Var.c.entrySet().iterator();
                    while (it.hasNext()) {
                        if (currentTimeMillis >= ((Long) ((Pair) ((Map.Entry) it.next()).getValue()).second).longValue()) {
                            it.remove();
                            z5 = true;
                        }
                    }
                    if (z5) {
                        if (hs7Var.c.isEmpty()) {
                            hg7 messagesStorage3 = is7Var.getMessagesStorage();
                            messagesStorage3.a.b(new jf7(messagesStorage3, hs7Var.a, b2));
                            arrayList5.remove(i9);
                            i9--;
                        } else {
                            hg7 messagesStorage4 = is7Var.getMessagesStorage();
                            messagesStorage4.a.b(new kd7(messagesStorage4, hs7Var, (byte) 15));
                        }
                    }
                    i9++;
                    z5 = z5;
                }
                if (z5) {
                    is7Var.e0(false);
                }
                is7Var.j0();
                break;
            case 12:
                PowerManager.WakeLock wakeLock = is7Var.Z;
                ArrayList arrayList6 = is7Var.b;
                if (i21.a) {
                    xc4.b("delay reached");
                }
                if (!arrayList6.isEmpty()) {
                    is7Var.e0(true);
                    arrayList6.clear();
                }
                try {
                    if (wakeLock.isHeld()) {
                        wakeLock.release();
                        break;
                    }
                } catch (Exception e5) {
                    xc4.g(e5, true);
                    return;
                }
                break;
            default:
                is7Var.getNotificationCenter().a(is7Var, jq7.a2);
                break;
        }
    }
}
