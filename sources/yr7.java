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
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final /* synthetic */ class yr7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ls7 b;

    public /* synthetic */ yr7(ls7 ls7Var, byte b) {
        this.a = b;
        this.b = ls7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        final byte b2 = 1;
        boolean z = false;
        boolean z2 = false;
        ls7 ls7Var = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = ls7Var.a;
                ArrayList arrayList2 = new ArrayList();
                for (int i = 0; i < arrayList.size(); i++) {
                    a77 a77Var = (a77) arrayList.get(i);
                    long B0 = a77.B0(a77Var.k);
                    TLRPC.Message message = a77Var.k;
                    if ((!message.mentioned || !(message.action instanceof TLRPC.TL_messageActionPinMessage)) && !ig3.B(B0) && (a77Var.k.peer_id.channel_id == 0 || a77Var.z4())) {
                        arrayList2.add(0, a77Var);
                    }
                }
                if (!arrayList2.isEmpty() && !hl.o2(false) && !qia.B) {
                    hl.d3(new as7(ls7Var, arrayList2, z2 ? 1 : 0));
                    break;
                }
                break;
            case 1:
                int i2 = Calendar.getInstance().get(11);
                if (i2 < 11 || i2 > 22) {
                    ls7Var.R();
                    break;
                } else {
                    ls7.m0.b(ls7Var.e0, null);
                    ls7Var.Z(true);
                    break;
                }
                break;
            case 2:
                ls7Var.z();
                break;
            case 3:
                try {
                    if (Math.abs(SystemClock.elapsedRealtime() - ls7Var.X) > 100) {
                        ls7Var.X = SystemClock.elapsedRealtime();
                        if (ls7Var.Y == null) {
                            SoundPool soundPool = new SoundPool(3, 1, 0);
                            ls7Var.Y = soundPool;
                            final boolean z3 = z ? 1 : 0;
                            soundPool.setOnLoadCompleteListener(new SoundPool.OnLoadCompleteListener() { // from class: hs7
                                @Override // android.media.SoundPool.OnLoadCompleteListener
                                public final void onLoadComplete(SoundPool soundPool2, int i3, int i4) {
                                    switch (z3) {
                                        case 0:
                                            if (i4 == 0) {
                                                try {
                                                    soundPool2.play(i3, 1.0f, 1.0f, 1, 0, 1.0f);
                                                    break;
                                                } catch (Exception e) {
                                                    ed4.g(e, true);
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
                                                    ed4.g(e2, true);
                                                }
                                            }
                                            break;
                                    }
                                }
                            });
                        }
                        int i3 = ls7Var.a0;
                        if (i3 == 0 && !ls7Var.c0) {
                            ls7Var.c0 = true;
                            i3 = ls7Var.Y.load(a.b, R.raw.sound_out, 1);
                            ls7Var.a0 = i3;
                        }
                        int i4 = i3;
                        if (i4 != 0) {
                            try {
                                ls7Var.Y.play(i4, 1.0f, 1.0f, 1, 0, 1.0f);
                                break;
                            } catch (Exception e) {
                                ed4.g(e, true);
                                return;
                            }
                        }
                    }
                } catch (Exception e2) {
                    ed4.g(e2, true);
                    return;
                }
                break;
            case 4:
                ls7Var.Z(false);
                break;
            case 5:
                ls7Var.getClass();
                if (Math.abs(SystemClock.elapsedRealtime()) > 500) {
                    try {
                        if (ls7Var.Y == null) {
                            SoundPool soundPool2 = new SoundPool(3, 1, 0);
                            ls7Var.Y = soundPool2;
                            soundPool2.setOnLoadCompleteListener(new SoundPool.OnLoadCompleteListener() { // from class: hs7
                                @Override // android.media.SoundPool.OnLoadCompleteListener
                                public final void onLoadComplete(SoundPool soundPool22, int i32, int i42) {
                                    switch (b2) {
                                        case 0:
                                            if (i42 == 0) {
                                                try {
                                                    soundPool22.play(i32, 1.0f, 1.0f, 1, 0, 1.0f);
                                                    break;
                                                } catch (Exception e3) {
                                                    ed4.g(e3, true);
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
                                                    ed4.g(e22, true);
                                                }
                                            }
                                            break;
                                    }
                                }
                            });
                        }
                        int i5 = ls7Var.Z;
                        if (i5 == 0 && !ls7Var.b0) {
                            ls7Var.b0 = true;
                            i5 = ls7Var.Y.load(a.b, R.raw.sound_in, 1);
                            ls7Var.Z = i5;
                        }
                        int i6 = i5;
                        if (i6 != 0) {
                            try {
                                ls7Var.Y.play(i6, 1.0f, 1.0f, 1, 0, 1.0f);
                                break;
                            } catch (Exception e3) {
                                ed4.g(e3, true);
                                return;
                            }
                        }
                    } catch (Exception e4) {
                        ed4.g(e4, true);
                        return;
                    }
                }
                break;
            case 6:
                ik6 ik6Var = ls7Var.c;
                ArrayList arrayList3 = ls7Var.a;
                int i7 = 0;
                boolean z4 = false;
                while (i7 < arrayList3.size()) {
                    a77 a77Var2 = (a77) arrayList3.get(i7);
                    if (a77Var2 != null && a77Var2.J) {
                        arrayList3.remove(i7);
                        i7--;
                        SparseArray sparseArray = (SparseArray) ik6Var.f(a77.B0(a77Var2.k));
                        if (sparseArray != null) {
                            sparseArray.remove(a77Var2.e1());
                            if (sparseArray.size() <= 0) {
                                ik6Var.l(a77.B0(a77Var2.k));
                            }
                        }
                        z4 = true;
                    }
                    i7++;
                    z4 = z4;
                }
                uh7 messagesStorage = ls7Var.getMessagesStorage();
                messagesStorage.a.c(new rf7(messagesStorage, (byte) 16));
                if (z4) {
                    ls7Var.Z(false);
                    break;
                }
                break;
            case 7:
                ls7Var.A();
                break;
            case 8:
                ArrayList arrayList4 = ls7Var.E;
                boolean isEmpty = arrayList4.isEmpty();
                arrayList4.clear();
                ls7Var.F.b();
                uh7 messagesStorage2 = ls7Var.getMessagesStorage();
                messagesStorage2.a.c(new rf7(messagesStorage2, (byte) 15));
                if (!isEmpty) {
                    ls7Var.Z(false);
                    break;
                }
                break;
            case 9:
                ik6 ik6Var2 = ls7Var.h;
                ls7.m0.b(ls7Var.e0, null);
                ls7Var.n.b();
                for (int i8 = 0; i8 < ik6Var2.m(); i8++) {
                    ls7.m0.b(((Integer) ik6Var2.n(i8)).intValue(), null);
                }
                ik6Var2.b();
                break;
            case 10:
                ls7Var.S(ls7Var.t());
                break;
            case 11:
                ArrayList arrayList5 = ls7Var.E;
                long currentTimeMillis = System.currentTimeMillis();
                int i9 = 0;
                boolean z5 = false;
                while (i9 < arrayList5.size()) {
                    ks7 ks7Var = (ks7) arrayList5.get(i9);
                    Iterator it = ks7Var.c.entrySet().iterator();
                    while (it.hasNext()) {
                        if (currentTimeMillis >= ((Long) ((Pair) ((Map.Entry) it.next()).getValue()).second).longValue()) {
                            it.remove();
                            z5 = true;
                        }
                    }
                    if (z5) {
                        if (ks7Var.c.isEmpty()) {
                            uh7 messagesStorage3 = ls7Var.getMessagesStorage();
                            messagesStorage3.a.c(new wg7(messagesStorage3, ks7Var.a, (byte) 2));
                            arrayList5.remove(i9);
                            i9--;
                        } else {
                            uh7 messagesStorage4 = ls7Var.getMessagesStorage();
                            messagesStorage4.a.c(new ya7(messagesStorage4, ks7Var, (byte) 25));
                        }
                    }
                    i9++;
                    z5 = z5;
                }
                if (z5) {
                    ls7Var.Z(false);
                }
                ls7Var.d0();
                break;
            case 12:
                PowerManager.WakeLock wakeLock = ls7Var.W;
                ArrayList arrayList6 = ls7Var.b;
                if (g11.a) {
                    ed4.b("delay reached");
                }
                if (!arrayList6.isEmpty()) {
                    ls7Var.Z(true);
                    arrayList6.clear();
                }
                try {
                    if (wakeLock.isHeld()) {
                        wakeLock.release();
                        break;
                    }
                } catch (Exception e5) {
                    ed4.g(e5, true);
                    return;
                }
                break;
            default:
                ls7Var.getNotificationCenter().a(ls7Var, lq7.Y1);
                break;
        }
    }
}
