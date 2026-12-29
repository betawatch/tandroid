// default package

import android.graphics.Typeface;
import j$.util.concurrent.ConcurrentHashMap;
import java.util.Comparator;
import org.telegram.messenger.MediaController;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final /* synthetic */ class wf6 implements Comparator {
    public final /* synthetic */ byte a;

    public /* synthetic */ wf6(byte b) {
        this.a = b;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        int compare;
        int i;
        int i2;
        switch (this.a) {
            case 4:
                TLRPC.MessageEntity messageEntity = (TLRPC.MessageEntity) obj;
                TLRPC.MessageEntity messageEntity2 = (TLRPC.MessageEntity) obj2;
                int i3 = messageEntity.offset;
                int i4 = messageEntity2.offset;
                if (i3 == i4) {
                    break;
                } else {
                    break;
                }
            case 6:
                long j = t9f.h(((Integer) obj).intValue()).c0;
                long j2 = t9f.h(((Integer) obj2).intValue()).c0;
                if (j <= j2) {
                    if (j < j2) {
                        break;
                    }
                } else {
                    break;
                }
                break;
            case 7:
                wo5 wo5Var = (wo5) obj;
                wo5 wo5Var2 = (wo5) obj2;
                int compare2 = Integer.compare(wo5Var.b, wo5Var2.b);
                if (compare2 == 0) {
                    break;
                }
                break;
            case 8:
                dc7 dc7Var = (dc7) obj;
                dc7 dc7Var2 = (dc7) obj2;
                ConcurrentHashMap concurrentHashMap = MediaController.N1;
                int j1 = dc7Var.j1();
                int j12 = dc7Var2.j1();
                long j3 = dc7Var.k.grouped_id;
                long j4 = dc7Var2.k.grouped_id;
                if (j1 >= 0 || j12 >= 0) {
                    if (j3 == 0 || j3 != j4) {
                        break;
                    } else {
                        compare = Integer.compare(j12, j1);
                    }
                } else if (j3 == 0 || j3 != j4) {
                    break;
                } else {
                    compare = Integer.compare(j1, j12);
                }
                break;
            case 9:
                int i5 = ((TLRPC.MessageEntity) obj).offset;
                int i6 = ((TLRPC.MessageEntity) obj2).offset;
                if (i5 <= i6) {
                    if (i5 < i6) {
                        break;
                    }
                } else {
                    break;
                }
                break;
            case 10:
                double d = ((mvc) obj).rating;
                double d2 = ((mvc) obj2).rating;
                if (d <= d2) {
                    if (d < d2) {
                        break;
                    }
                } else {
                    break;
                }
                break;
            case 11:
                double d3 = ((mvc) obj).rating;
                double d4 = ((mvc) obj2).rating;
                if (d3 <= d4) {
                    if (d3 < d4) {
                        break;
                    }
                } else {
                    break;
                }
                break;
            case 12:
                double d5 = ((mvc) obj).rating;
                double d6 = ((mvc) obj2).rating;
                if (d5 <= d6) {
                    if (d5 < d6) {
                        break;
                    }
                } else {
                    break;
                }
                break;
            case 13:
                int i7 = ((TLRPC.MessageEntity) obj).offset;
                int i8 = ((TLRPC.MessageEntity) obj2).offset;
                if (i7 <= i8) {
                    if (i7 < i8) {
                        break;
                    }
                } else {
                    break;
                }
                break;
            case 16:
                int i9 = ((TLRPC.MessageEntity) obj).offset;
                int i10 = ((TLRPC.MessageEntity) obj2).offset;
                if (i9 <= i10) {
                    if (i9 < i10) {
                        break;
                    }
                } else {
                    break;
                }
                break;
            case 20:
                rvc rvcVar = (rvc) obj;
                rvc rvcVar2 = (rvc) obj2;
                int Z1 = mk7.Z1(rvcVar);
                int Z12 = mk7.Z1(rvcVar2);
                if (Z1 == Z12) {
                    if (Z1 != 0) {
                        if (Z1 != 1) {
                            if (Z1 == 2) {
                                long W1 = mk7.W1(rvcVar);
                                long W12 = mk7.W1(rvcVar2);
                                if (W1 != W12) {
                                    Typeface typeface = nm.a;
                                    if (W1 != W12) {
                                        if (W1 <= W12) {
                                            break;
                                        } else {
                                            break;
                                        }
                                    }
                                } else {
                                    break;
                                }
                            }
                        } else {
                            break;
                        }
                    } else {
                        break;
                    }
                } else {
                    break;
                }
                break;
            case 22:
                dc7 dc7Var3 = (dc7) obj;
                dc7 dc7Var4 = (dc7) obj2;
                if (dc7Var3.k.date != dc7Var4.k.date || dc7Var3.j1() < 0 || dc7Var4.j1() < 0) {
                    i = dc7Var4.k.date;
                    i2 = dc7Var3.k.date;
                } else {
                    i = dc7Var4.j1();
                    i2 = dc7Var3.j1();
                }
                break;
            case 24:
                uoc uocVar = (uoc) obj;
                uoc uocVar2 = (uoc) obj2;
                int i11 = uocVar.count;
                int i12 = uocVar2.count;
                if (i11 != i12) {
                    break;
                } else {
                    break;
                }
            case 25:
                uoc uocVar3 = (uoc) obj;
                uoc uocVar4 = (uoc) obj2;
                int i13 = uocVar3.count;
                int i14 = uocVar4.count;
                if (i13 != i14) {
                    break;
                } else {
                    break;
                }
            case 26:
                int i15 = ((sj7) obj).f;
                int i16 = ((sj7) obj2).f;
                if (i15 <= i16) {
                    if (i15 < i16) {
                        break;
                    }
                } else {
                    break;
                }
                break;
            case 27:
                y1d y1dVar = (y1d) obj;
                y1d y1dVar2 = (y1d) obj2;
                break;
        }
        return nm.A(((y1d) obj).pts, ((y1d) obj2).pts);
    }

    public /* synthetic */ wf6(ax7 ax7Var, byte b) {
        this.a = b;
    }
}
