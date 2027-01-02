// default package

import android.content.Context;
import java.util.Locale;
import org.telegram.SQLite.SQLiteCursor;
import org.telegram.SQLite.SQLiteDatabase;
import org.telegram.SQLite.SQLitePreparedStatement;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.NativeByteBuffer;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class yb2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ long c;
    public final /* synthetic */ long d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;

    public /* synthetic */ yb2(uv5 uv5Var, int i, long j, long j2, ku1 ku1Var, ave aveVar) {
        this.a = (byte) 0;
        this.e = uv5Var;
        this.b = i;
        this.c = j;
        this.d = j2;
        this.f = ku1Var;
        this.h = aveVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0274  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0279  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x028a  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x028f  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x01b5  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x01ba  */
    /* JADX WARN: Type inference failed for: r14v0 */
    /* JADX WARN: Type inference failed for: r14v7 */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        int i;
        gt9 gt9Var;
        SQLiteCursor sQLiteCursor;
        boolean z;
        SQLitePreparedStatement sQLitePreparedStatement;
        SQLiteDatabase sQLiteDatabase;
        StringBuilder sb;
        SQLitePreparedStatement executeFast;
        SQLiteCursor sQLiteCursor2;
        SQLiteDatabase sQLiteDatabase2;
        boolean z2;
        String str;
        NativeByteBuffer byteBufferValue;
        byte b = this.a;
        long j = this.d;
        int i2 = 2;
        long j2 = this.c;
        int i3 = this.b;
        int i4 = 0;
        Object obj = this.h;
        Object obj2 = this.f;
        Object obj3 = this.e;
        switch (b) {
            case 0:
                int i5 = 4;
                ku1 ku1Var = (ku1) obj2;
                ave aveVar = (ave) obj;
                ((uv5) obj3).v();
                rd7 w1 = rd7.w1(i3);
                long j3 = this.c;
                long j4 = this.d;
                boolean t2 = w1.t2(j3, j4, null);
                is7.o(i3).L(j3, j4, !t2);
                if (d41.a(ku1Var)) {
                    if (t2) {
                        i = 0;
                    } else {
                        i5 = 3;
                        i = ConnectionsManager.DEFAULT_DATACENTER_ID;
                    }
                    d41.z(ku1Var, i5, i, aveVar).j();
                    return;
                }
                return;
            case 1:
                ya6 ya6Var = (ya6) obj3;
                bvb bvbVar = (bvb) obj2;
                h1d h1dVar = (h1d) obj;
                ya6Var.b(i3);
                if ("BALANCE_TOO_LOW".equalsIgnoreCase(bvbVar.text)) {
                    Context context = ya6Var.getContext();
                    e53 e53Var = new e53();
                    long j5 = this.d;
                    long j6 = this.c;
                    new dxa(context, e53Var, j6, 17, "", new j50((Object) ya6Var, j5, (TLObject) h1dVar, j6, (byte) 6), ya6Var.Q).show();
                    return;
                }
                if (!"GROUPCALL_INVALID".equalsIgnoreCase(bvbVar.text)) {
                    new d41(ya6Var.b, new e53()).f0(bvbVar, true);
                    return;
                }
                gb6 gb6Var = ya6Var.T;
                if (gb6Var != null) {
                    gb6Var.G();
                    return;
                }
                return;
            case 2:
                ut6 ut6Var = (ut6) obj3;
                igb igbVar = (igb) obj2;
                q97 q97Var = (q97) obj;
                igb igbVar2 = (igb) ut6Var.B1.get(j2 + "_" + j);
                if (igbVar2 != null) {
                    igbVar = igbVar2;
                }
                if (q97Var != null) {
                    q97Var.a(igbVar);
                }
                ut6Var.getNotificationCenter().k(69, igbVar, Integer.valueOf(i3));
                return;
            case 3:
                rd7 rd7Var = (rd7) obj3;
                r2c r2cVar = (r2c) obj2;
                int[] iArr = (int[]) obj;
                long j7 = this.d;
                if (j2 == 0) {
                    hg7 messagesStorage = rd7Var.getMessagesStorage();
                    messagesStorage.a.b(new jf7(messagesStorage, j7, (byte) 2));
                }
                q8e q8eVar = new q8e();
                q8eVar.peer = rd7Var.n1(j7);
                q8eVar.parent_peer = r2cVar;
                if (i3 == 0 && j2 == 0) {
                    int i6 = 0;
                    while (true) {
                        if (i6 >= rd7Var.J1().j.size()) {
                            gt9Var = null;
                        } else if (((gt9) rd7Var.J1().j.get(i6)).a == j7) {
                            gt9Var = (gt9) rd7Var.J1().j.get(i6);
                        } else {
                            i6++;
                        }
                    }
                    if (gt9Var != null) {
                        iArr[0] = Math.max(iArr[0], gt9Var.c);
                        ht9 J1 = rd7Var.J1();
                        J1.g -= J1.i(j7);
                        J1.k();
                    }
                    int i7 = iArr[0];
                    if (i7 <= 0) {
                        i7 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                    }
                    q8eVar.max_id = i7;
                }
                rd7Var.getConnectionsManager().sendRequest(q8eVar, new iu0((Object) rd7Var, j7, (Object) iArr, (Object) r2cVar, (byte) 5), 64);
                return;
            case 4:
                hg7 hg7Var = (hg7) obj3;
                String str2 = (String) obj2;
                ho7 ho7Var = (ho7) obj;
                long currentTimeMillis = System.currentTimeMillis();
                try {
                    try {
                        sQLiteDatabase = hg7Var.b;
                        sb = new StringBuilder("DELETE FROM onchain_offer_intents WHERE used_at < ");
                    } catch (Exception e) {
                        e = e;
                    }
                    try {
                        sb.append(currentTimeMillis - 1800000);
                        sb.append(" OR used_at > ");
                        sb.append(currentTimeMillis);
                        sQLiteDatabase.executeFast(sb.toString()).stepThis().dispose();
                        hg7Var = hg7Var;
                        SQLiteCursor queryFinalized = hg7Var.b.queryFinalized("SELECT random_id FROM onchain_offer_intents WHERE slug = ? AND amount = ? AND duration = ?", str2, Long.valueOf(j), Integer.valueOf(i3));
                        try {
                            try {
                                if (queryFinalized.next()) {
                                    try {
                                        j2 = queryFinalized.longValue(0);
                                    } catch (Exception e2) {
                                        e = e2;
                                        sQLiteCursor = queryFinalized;
                                        z = true;
                                        sQLitePreparedStatement = null;
                                        try {
                                            hg7Var.p(e, z);
                                            if (sQLiteCursor != null) {
                                                sQLiteCursor.dispose();
                                            }
                                            if (sQLitePreparedStatement != null) {
                                                sQLitePreparedStatement.dispose();
                                            }
                                            pm.h3(new uu(ho7Var, j2, (byte) 21));
                                            return;
                                        } catch (Throwable th) {
                                            th = th;
                                            if (sQLiteCursor != null) {
                                                sQLiteCursor.dispose();
                                            }
                                            if (sQLitePreparedStatement != null) {
                                                sQLitePreparedStatement.dispose();
                                            }
                                            throw th;
                                        }
                                    }
                                }
                                queryFinalized.dispose();
                                executeFast = hg7Var.b.executeFast("REPLACE INTO onchain_offer_intents VALUES(?, ?, ?, ?, ?)");
                            } catch (Exception e3) {
                                e = e3;
                                sQLiteCursor = queryFinalized;
                                z = true;
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            sQLiteCursor = queryFinalized;
                            sQLitePreparedStatement = null;
                            if (sQLiteCursor != null) {
                            }
                            if (sQLitePreparedStatement != null) {
                            }
                            throw th;
                        }
                    } catch (Exception e4) {
                        e = e4;
                        hg7Var = hg7Var;
                        z = true;
                        sQLiteCursor = null;
                        sQLitePreparedStatement = null;
                        hg7Var.p(e, z);
                        if (sQLiteCursor != null) {
                        }
                        if (sQLitePreparedStatement != null) {
                        }
                        pm.h3(new uu(ho7Var, j2, (byte) 21));
                        return;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    sQLiteCursor = null;
                }
                try {
                    executeFast.bindString(1, str2);
                    executeFast.bindLong(2, j);
                    executeFast.bindInteger(3, i3);
                    executeFast.bindLong(4, j2);
                    executeFast.bindLong(5, currentTimeMillis);
                    executeFast.step();
                    executeFast.dispose();
                } catch (Exception e5) {
                    e = e5;
                    sQLitePreparedStatement = executeFast;
                    z = true;
                    sQLiteCursor = null;
                    hg7Var.p(e, z);
                    if (sQLiteCursor != null) {
                    }
                    if (sQLitePreparedStatement != null) {
                    }
                    pm.h3(new uu(ho7Var, j2, (byte) 21));
                    return;
                } catch (Throwable th4) {
                    th = th4;
                    sQLitePreparedStatement = executeFast;
                    sQLiteCursor = null;
                    if (sQLiteCursor != null) {
                    }
                    if (sQLitePreparedStatement != null) {
                    }
                    throw th;
                }
                pm.h3(new uu(ho7Var, j2, (byte) 21));
                return;
            case 5:
                hg7 hg7Var2 = (hg7) obj3;
                String str3 = (String) obj2;
                String str4 = (String) obj;
                try {
                    hg7Var2.b.beginTransaction();
                    int i8 = 0;
                    while (true) {
                        SQLiteDatabase sQLiteDatabase3 = hg7Var2.b;
                        if (i8 >= i2) {
                            sQLiteDatabase3.commitTransaction();
                            SQLiteDatabase sQLiteDatabase4 = hg7Var2.b;
                            if (sQLiteDatabase4 != null) {
                                sQLiteDatabase4.commitTransaction();
                                return;
                            }
                            return;
                        }
                        Locale locale = Locale.US;
                        SQLiteCursor queryFinalized2 = sQLiteDatabase3.queryFinalized("SELECT data FROM " + (i8 == 0 ? "messages_v2" : "messages_topics") + " WHERE mid = " + i3 + " AND uid = " + j2, new Object[i4]);
                        try {
                            if (!queryFinalized2.next() || (byteBufferValue = queryFinalized2.byteBufferValue(i4)) == null) {
                                z2 = i4;
                                str = str4;
                            } else {
                                a9c TLdeserialize = a9c.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(i4), i4);
                                if (TLdeserialize != null) {
                                    z2 = i4;
                                    str = str4;
                                    pvd.b(TLdeserialize, byteBufferValue, hg7Var2.getUserConfig().n);
                                } else {
                                    z2 = i4;
                                    str = str4;
                                }
                                byteBufferValue.reuse();
                                if (TLdeserialize != null) {
                                    fec fecVar = TLdeserialize.media;
                                    if (fecVar instanceof kfc) {
                                        kfc kfcVar = (kfc) fecVar;
                                        if (str3 != null) {
                                            kfcVar.public_data = str3.isEmpty() ? null : str3;
                                            kfcVar.public_data_hash = j;
                                        }
                                        if (str != null) {
                                            kfcVar.chat_data = str.isEmpty() ? null : str;
                                        }
                                        SQLitePreparedStatement executeFast2 = hg7Var2.b.executeFast("UPDATE " + (i8 == 0 ? "messages_v2" : "messages_topics") + " SET data = ? WHERE mid = ? AND uid = ?");
                                        n57.G5(TLdeserialize);
                                        NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(TLdeserialize.getObjectSize());
                                        TLdeserialize.serializeToStream(nativeByteBuffer);
                                        executeFast2.requery();
                                        executeFast2.bindByteBuffer(1, nativeByteBuffer);
                                        executeFast2.bindInteger(2, i3);
                                        executeFast2.bindLong(3, j2);
                                        executeFast2.step();
                                        nativeByteBuffer.reuse();
                                        executeFast2.dispose();
                                    }
                                }
                            }
                            queryFinalized2.dispose();
                            i8++;
                            str4 = str;
                            i4 = z2;
                            i2 = 2;
                        } catch (Exception e6) {
                            e = e6;
                            sQLiteCursor2 = queryFinalized2;
                            try {
                                hg7Var2.p(e, true);
                                SQLiteDatabase sQLiteDatabase5 = hg7Var2.b;
                                if (sQLiteDatabase5 != null) {
                                    sQLiteDatabase5.commitTransaction();
                                }
                                if (sQLiteCursor2 != null) {
                                    sQLiteCursor2.dispose();
                                    return;
                                }
                                return;
                            } catch (Throwable th5) {
                                th = th5;
                                sQLiteDatabase2 = hg7Var2.b;
                                if (sQLiteDatabase2 != null) {
                                    sQLiteDatabase2.commitTransaction();
                                }
                                if (sQLiteCursor2 != null) {
                                    sQLiteCursor2.dispose();
                                }
                                throw th;
                            }
                        } catch (Throwable th6) {
                            th = th6;
                            sQLiteCursor2 = queryFinalized2;
                            sQLiteDatabase2 = hg7Var2.b;
                            if (sQLiteDatabase2 != null) {
                            }
                            if (sQLiteCursor2 != null) {
                            }
                            throw th;
                        }
                    }
                } catch (Exception e7) {
                    e = e7;
                    sQLiteCursor2 = null;
                } catch (Throwable th7) {
                    th = th7;
                    sQLiteCursor2 = null;
                }
                break;
            case 6:
                kxc kxcVar = (kxc) obj3;
                mqa mqaVar = (mqa) obj2;
                String str5 = (String) obj;
                String str6 = kxcVar.slug;
                int i9 = this.b;
                ww7.q(i9, str6, true);
                String str7 = kxcVar.slug;
                long j8 = j2 != 0 ? j2 : j;
                jq7 f = jq7.f(i9);
                sw7 sw7Var = new sw7(new fq7[]{r19}, f);
                uw7 uw7Var = new uw7(str7, i9, j8, sw7Var);
                f.a(uw7Var, 1);
                pm.i3(sw7Var, 600000L);
                mqaVar.run();
                ww7.x(kxcVar, md6.a0(null, null, 2131749281, str5), null);
                return;
            default:
                Context context2 = (Context) obj3;
                int i10 = this.b;
                nu0 g = nu0.g(i10);
                long j9 = this.c;
                g.f(context2, j9, this.d, new rg1((ny0[]) obj2, context2, i10, j9, (ave) obj, (byte) 2));
                return;
        }
    }

    public /* synthetic */ yb2(int i, Object obj, long j, long j2, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = i;
        this.e = obj;
        this.c = j;
        this.d = j2;
        this.f = obj2;
        this.h = obj3;
    }

    public /* synthetic */ yb2(ya6 ya6Var, int i, bvb bvbVar, long j, long j2, h1d h1dVar) {
        this.a = (byte) 1;
        this.e = ya6Var;
        this.b = i;
        this.f = bvbVar;
        this.c = j;
        this.d = j2;
        this.h = h1dVar;
    }

    public /* synthetic */ yb2(ut6 ut6Var, long j, long j2, igb igbVar, q97 q97Var, int i) {
        this.a = (byte) 2;
        this.e = ut6Var;
        this.c = j;
        this.d = j2;
        this.f = igbVar;
        this.h = q97Var;
        this.b = i;
    }

    public /* synthetic */ yb2(rd7 rd7Var, long j, long j2, r2c r2cVar, int i, int[] iArr) {
        this.a = (byte) 3;
        this.e = rd7Var;
        this.c = j;
        this.d = j2;
        this.f = r2cVar;
        this.b = i;
        this.h = iArr;
    }

    public /* synthetic */ yb2(hg7 hg7Var, int i, long j, String str, long j2, String str2) {
        this.a = (byte) 5;
        this.e = hg7Var;
        this.b = i;
        this.c = j;
        this.f = str;
        this.d = j2;
        this.h = str2;
    }

    public /* synthetic */ yb2(hg7 hg7Var, long j, String str, long j2, int i, ho7 ho7Var) {
        this.a = (byte) 4;
        this.e = hg7Var;
        this.c = j;
        this.f = str;
        this.d = j2;
        this.b = i;
        this.h = ho7Var;
    }
}
