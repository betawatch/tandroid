// default package

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Locale;
import org.telegram.SQLite.SQLiteCursor;
import org.telegram.SQLite.SQLiteDatabase;
import org.telegram.SQLite.SQLitePreparedStatement;
import org.telegram.tgnet.NativeByteBuffer;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final /* synthetic */ class xic implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bjc b;

    public /* synthetic */ xic(bjc bjcVar, byte b) {
        this.a = b;
        this.b = bjcVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:40:0x007c, code lost:
    
        if (r1 == null) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x00d5, code lost:
    
        if (r1 != null) goto L45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x00e2, code lost:
    
        bm.f3(new xic(r3, 3));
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
        bjc bjcVar = this.b;
        int i = 0;
        switch (b) {
            case 0:
                ArrayList arrayList = bjcVar.b;
                while (i < arrayList.size()) {
                    if (((ajc) arrayList.get(i)).a() <= 0) {
                        arrayList.remove(i);
                        i--;
                    }
                    i++;
                }
                bjcVar.d();
                return;
            case 1:
                SQLiteDatabase sQLiteDatabase = am7.a0(bjcVar.a).b;
                try {
                    try {
                        sQLiteDatabase.executeFast("DELETE FROM unconfirmed_auth WHERE 1").stepThis().dispose();
                        sQLitePreparedStatement = sQLiteDatabase.executeFast("REPLACE INTO unconfirmed_auth VALUES(?)");
                        ArrayList arrayList2 = bjcVar.b;
                        int size = arrayList2.size();
                        while (i < size) {
                            Object obj = arrayList2.get(i);
                            i++;
                            ajc ajcVar = (ajc) obj;
                            sQLitePreparedStatement.requery();
                            NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(ajcVar.getObjectSize());
                            ajcVar.serializeToStream(nativeByteBuffer);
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
                bjc bjcVar2 = this.b;
                int i2 = bjcVar2.a;
                SQLiteDatabase sQLiteDatabase2 = am7.a0(i2).b;
                try {
                    try {
                        Locale locale = Locale.US;
                        sQLiteCursor = sQLiteDatabase2.queryFinalized("SELECT data FROM unconfirmed_auth", new Object[0]);
                        while (sQLiteCursor.next()) {
                            NativeByteBuffer byteBufferValue = sQLiteCursor.byteBufferValue(0);
                            if (byteBufferValue != null) {
                                try {
                                    ajc ajcVar2 = new ajc(bjcVar2, byteBufferValue);
                                    long j = ajcVar2.c;
                                    arrayList5.add(ajcVar2);
                                    hashSet.add(Long.valueOf(ajcVar2.b));
                                    if (ajcVar2.a && !arrayList4.contains(Long.valueOf(j))) {
                                        arrayList4.add(Long.valueOf(j));
                                    }
                                } catch (Exception e2) {
                                    cg4.g(e2, true);
                                }
                            }
                        }
                        am7.a0(i2).m0(arrayList4, arrayList3, false);
                    } catch (Exception e3) {
                        cg4.g(e3, true);
                        break;
                    }
                    sQLiteCursor.dispose();
                    bm.f3(new b2b((Object) bjcVar2, arrayList3, (Object) hashSet, (Object) arrayList5, (byte) 21));
                    return;
                } finally {
                }
            default:
                bjcVar.g = false;
                return;
        }
    }
}
