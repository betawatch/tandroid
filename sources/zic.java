// default package

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Locale;
import org.telegram.SQLite.SQLiteCursor;
import org.telegram.SQLite.SQLiteDatabase;
import org.telegram.SQLite.SQLitePreparedStatement;
import org.telegram.tgnet.NativeByteBuffer;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final /* synthetic */ class zic implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ djc b;

    public /* synthetic */ zic(djc djcVar, byte b) {
        this.a = b;
        this.b = djcVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:40:0x007c, code lost:
    
        if (r1 == null) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x00d5, code lost:
    
        if (r1 != null) goto L45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x00e2, code lost:
    
        bm.f3(new zic(r3, 3));
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x00eb, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x00df, code lost:
    
        r1.dispose();
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x00dd, code lost:
    
        if (r1 == null) goto L46;
     */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        byte b = this.a;
        SQLitePreparedStatement sQLitePreparedStatement = null;
        r1 = null;
        SQLiteCursor sQLiteCursor = null;
        sQLitePreparedStatement = null;
        djc djcVar = this.b;
        int i = 0;
        switch (b) {
            case 0:
                ArrayList arrayList = djcVar.b;
                while (i < arrayList.size()) {
                    if (((cjc) arrayList.get(i)).a() <= 0) {
                        arrayList.remove(i);
                        i--;
                    }
                    i++;
                }
                djcVar.d();
                return;
            case 1:
                SQLiteDatabase sQLiteDatabase = cm7.a0(djcVar.a).b;
                try {
                    try {
                        sQLiteDatabase.executeFast("DELETE FROM unconfirmed_auth WHERE 1").stepThis().dispose();
                        sQLitePreparedStatement = sQLiteDatabase.executeFast("REPLACE INTO unconfirmed_auth VALUES(?)");
                        ArrayList arrayList2 = djcVar.b;
                        int size = arrayList2.size();
                        while (i < size) {
                            Object obj = arrayList2.get(i);
                            i++;
                            cjc cjcVar = (cjc) obj;
                            sQLitePreparedStatement.requery();
                            NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(cjcVar.getObjectSize());
                            cjcVar.serializeToStream(nativeByteBuffer);
                            sQLitePreparedStatement.bindByteBuffer(1, nativeByteBuffer);
                            sQLitePreparedStatement.step();
                        }
                        break;
                    } catch (Exception e) {
                        cg4.g(e, true);
                        break;
                    }
                } finally {
                }
            case 2:
                ArrayList arrayList3 = new ArrayList();
                ArrayList arrayList4 = new ArrayList();
                HashSet hashSet = new HashSet();
                ArrayList arrayList5 = new ArrayList();
                djc djcVar2 = this.b;
                int i2 = djcVar2.a;
                SQLiteDatabase sQLiteDatabase2 = cm7.a0(i2).b;
                try {
                    try {
                        Locale locale = Locale.US;
                        sQLiteCursor = sQLiteDatabase2.queryFinalized("SELECT data FROM unconfirmed_auth", new Object[0]);
                        while (sQLiteCursor.next()) {
                            NativeByteBuffer byteBufferValue = sQLiteCursor.byteBufferValue(0);
                            if (byteBufferValue != null) {
                                try {
                                    cjc cjcVar2 = new cjc(djcVar2, byteBufferValue);
                                    long j = cjcVar2.c;
                                    arrayList5.add(cjcVar2);
                                    hashSet.add(Long.valueOf(cjcVar2.b));
                                    if (cjcVar2.a && !arrayList4.contains(Long.valueOf(j))) {
                                        arrayList4.add(Long.valueOf(j));
                                    }
                                } catch (Exception e2) {
                                    cg4.g(e2, true);
                                }
                            }
                        }
                        cm7.a0(i2).m0(arrayList4, arrayList3, false);
                    } catch (Exception e3) {
                        cg4.g(e3, true);
                        break;
                    }
                    sQLiteCursor.dispose();
                    bm.f3(new d2b((Object) djcVar2, arrayList3, (Object) hashSet, (Object) arrayList5, (byte) 21));
                    return;
                } finally {
                }
            default:
                djcVar.g = false;
                return;
        }
    }
}
