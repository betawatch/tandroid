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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public abstract class ytb extends View {
    public static final /* synthetic */ int a = 0;

    public static void a(int i, bsb bsbVar) {
        utb utbVar;
        if (bsbVar != null) {
            try {
                String string = pq7.v1(i).d4.getString("story_privacy2", null);
                if (string == null) {
                    utbVar = new utb();
                } else {
                    SerializedData serializedData = new SerializedData(Utilities.v(string));
                    utbVar = b(serializedData);
                    serializedData.cleanup();
                    if (utbVar.f.isEmpty() && utbVar.b.isEmpty()) {
                        utbVar = new utb();
                    } else {
                        HashSet hashSet = new HashSet();
                        hashSet.addAll(utbVar.c);
                        Iterator it = utbVar.d.values().iterator();
                        while (it.hasNext()) {
                            hashSet.addAll((ArrayList) it.next());
                        }
                        if (!hashSet.isEmpty()) {
                            et7 a0 = et7.a0(i);
                            a0.a.b(new s89((Object) a0, (Object) hashSet, i, (byte) 23));
                        }
                    }
                }
            } catch (Exception e) {
                tk4.g(e, true);
                utbVar = new utb();
            }
            bsbVar.E0 = utbVar;
            bsbVar.F0.clear();
            bsbVar.F0.addAll(bsbVar.E0.b);
            if (hwc.h(i).p()) {
                bsbVar.I0 = pq7.v1(i).d4.getInt("story_period", 86400);
            } else {
                bsbVar.I0 = 86400;
            }
        }
    }

    public static utb b(SerializedData serializedData) {
        boolean z = true;
        int readInt32 = serializedData.readInt32(true);
        if (serializedData.readInt32(true) != 481674261) {
            jr4.h("wrong Vector magic in TL_StoryPrivacy");
            return null;
        }
        int readInt322 = serializedData.readInt32(true);
        ArrayList arrayList = new ArrayList(readInt322);
        for (int i = 0; i < readInt322; i++) {
            arrayList.add(TLRPC.InputUser.TLdeserialize(serializedData, serializedData.readInt32(true), true));
        }
        if (serializedData.readInt32(true) != 481674261) {
            jr4.h("wrong Vector magic in TL_StoryPrivacy (2)");
            return null;
        }
        int readInt323 = serializedData.readInt32(true);
        ArrayList arrayList2 = new ArrayList(readInt323);
        for (int i2 = 0; i2 < readInt323; i2++) {
            arrayList2.add(Long.valueOf(serializedData.readInt64(true)));
        }
        if (serializedData.readInt32(true) != 481674261) {
            jr4.h("wrong Vector magic in TL_StoryPrivacy (3)");
            return null;
        }
        int readInt324 = serializedData.readInt32(true);
        HashMap hashMap = new HashMap();
        int i3 = 0;
        while (i3 < readInt324) {
            long readInt64 = serializedData.readInt64(z);
            if (serializedData.readInt32(z) != 481674261) {
                jr4.h("wrong Vector magic in TL_StoryPrivacy (4)");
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
        utb utbVar = new utb(readInt32, arrayList, 0);
        ArrayList arrayList4 = utbVar.c;
        arrayList4.clear();
        arrayList4.addAll(arrayList2);
        HashMap hashMap2 = utbVar.d;
        hashMap2.clear();
        hashMap2.putAll(hashMap);
        return utbVar;
    }

    public static void c(SerializedData serializedData, utb utbVar) {
        int i = utbVar.a;
        HashMap hashMap = utbVar.d;
        ArrayList arrayList = utbVar.c;
        serializedData.writeInt32(i);
        serializedData.writeInt32(Vector.constructor);
        ArrayList arrayList2 = utbVar.e;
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
