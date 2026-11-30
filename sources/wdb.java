// default package

import android.view.View;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.SerializedData;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public abstract class wdb extends View {
    public static final /* synthetic */ int a = 0;

    public static void a(int i, zbb zbbVar) {
        sdb sdbVar;
        if (zbbVar != null) {
            try {
                String string = ef7.s1(i).Y3.getString("story_privacy2", null);
                if (string == null) {
                    sdbVar = new sdb();
                } else {
                    SerializedData serializedData = new SerializedData(Utilities.v(string));
                    sdbVar = b(serializedData);
                    serializedData.cleanup();
                    if (sdbVar.f.isEmpty() && sdbVar.b.isEmpty()) {
                        sdbVar = new sdb();
                    } else {
                        HashSet hashSet = new HashSet();
                        hashSet.addAll(sdbVar.c);
                        Iterator it = sdbVar.d.values().iterator();
                        while (it.hasNext()) {
                            hashSet.addAll((ArrayList) it.next());
                        }
                        if (!hashSet.isEmpty()) {
                            uh7 a0 = uh7.a0(i);
                            a0.a.c(new o69((Object) a0, (Object) hashSet, i, (byte) 20));
                        }
                    }
                }
            } catch (Exception e) {
                ed4.g(e, true);
                sdbVar = new sdb();
            }
            zbbVar.E0 = sdbVar;
            zbbVar.F0.clear();
            zbbVar.F0.addAll(zbbVar.E0.b);
            if (wec.h(i).p()) {
                zbbVar.I0 = ef7.s1(i).Y3.getInt("story_period", 86400);
            } else {
                zbbVar.I0 = 86400;
            }
        }
    }

    public static sdb b(SerializedData serializedData) {
        boolean z = true;
        int readInt32 = serializedData.readInt32(true);
        if (serializedData.readInt32(true) != 481674261) {
            oj4.i("wrong Vector magic in TL_StoryPrivacy");
            return null;
        }
        int readInt322 = serializedData.readInt32(true);
        ArrayList arrayList = new ArrayList(readInt322);
        for (int i = 0; i < readInt322; i++) {
            arrayList.add(TLRPC.InputUser.TLdeserialize(serializedData, serializedData.readInt32(true), true));
        }
        if (serializedData.readInt32(true) != 481674261) {
            oj4.i("wrong Vector magic in TL_StoryPrivacy (2)");
            return null;
        }
        int readInt323 = serializedData.readInt32(true);
        ArrayList arrayList2 = new ArrayList(readInt323);
        for (int i2 = 0; i2 < readInt323; i2++) {
            arrayList2.add(Long.valueOf(serializedData.readInt64(true)));
        }
        if (serializedData.readInt32(true) != 481674261) {
            oj4.i("wrong Vector magic in TL_StoryPrivacy (3)");
            return null;
        }
        int readInt324 = serializedData.readInt32(true);
        HashMap hashMap = new HashMap();
        int i3 = 0;
        while (i3 < readInt324) {
            long readInt64 = serializedData.readInt64(z);
            if (serializedData.readInt32(z) != 481674261) {
                oj4.i("wrong Vector magic in TL_StoryPrivacy (4)");
                return null;
            }
            int readInt325 = serializedData.readInt32(z);
            ArrayList arrayList3 = new ArrayList(readInt325);
            int i4 = 0;
            while (i4 < readInt325) {
                arrayList3.add(Long.valueOf(serializedData.readInt64(z)));
                i4++;
                z = true;
            }
            hashMap.put(Long.valueOf(readInt64), arrayList3);
            i3++;
            z = true;
        }
        HashSet hashSet = new HashSet();
        hashSet.addAll(arrayList2);
        Iterator it = hashMap.values().iterator();
        while (it.hasNext()) {
            hashSet.addAll((ArrayList) it.next());
        }
        sdb sdbVar = new sdb(readInt32, arrayList, 0);
        ArrayList arrayList4 = sdbVar.c;
        arrayList4.clear();
        arrayList4.addAll(arrayList2);
        HashMap hashMap2 = sdbVar.d;
        hashMap2.clear();
        hashMap2.putAll(hashMap);
        return sdbVar;
    }

    public static void c(SerializedData serializedData, sdb sdbVar) {
        int i = sdbVar.a;
        HashMap hashMap = sdbVar.d;
        ArrayList arrayList = sdbVar.c;
        serializedData.writeInt32(i);
        serializedData.writeInt32(Vector.constructor);
        ArrayList arrayList2 = sdbVar.e;
        serializedData.writeInt32(arrayList2.size());
        int size = arrayList2.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList2.get(i2);
            i2++;
            ((TLRPC.InputUser) obj).serializeToStream(serializedData);
        }
        serializedData.writeInt32(Vector.constructor);
        serializedData.writeInt32(arrayList.size());
        int size2 = arrayList.size();
        int i3 = 0;
        while (i3 < size2) {
            Object obj2 = arrayList.get(i3);
            i3++;
            serializedData.writeInt64(((Long) obj2).longValue());
        }
        serializedData.writeInt32(Vector.constructor);
        serializedData.writeInt32(hashMap.size());
        for (Map.Entry entry : hashMap.entrySet()) {
            serializedData.writeInt64(((Long) entry.getKey()).longValue());
            serializedData.writeInt32(Vector.constructor);
            serializedData.writeInt32(((ArrayList) entry.getValue()).size());
            ArrayList arrayList3 = (ArrayList) entry.getValue();
            int size3 = arrayList3.size();
            int i4 = 0;
            while (i4 < size3) {
                Object obj3 = arrayList3.get(i4);
                i4++;
                serializedData.writeInt64(((Long) obj3).longValue());
            }
        }
    }
}
