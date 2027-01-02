// default package

import android.content.SharedPreferences;
import android.text.TextUtils;
import j$.util.DesugarCollections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class zr2 extends pr2 {
    public final /* synthetic */ byte d;
    public final Object e;
    public final int f;
    public volatile Object g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zr2(String str, Set set, int i, byte b) {
        super(str);
        this.d = b;
        switch (b) {
            case 1:
                super(str);
                Set unmodifiableSet = DesugarCollections.unmodifiableSet(new HashSet(set));
                this.e = unmodifiableSet;
                this.f = i;
                this.g = unmodifiableSet;
                break;
            default:
                Set unmodifiableSet2 = DesugarCollections.unmodifiableSet(new HashSet(set));
                this.e = unmodifiableSet2;
                this.f = i;
                this.g = unmodifiableSet2;
                break;
        }
    }

    @Override // pr2
    public final boolean b(SharedPreferences.Editor editor, e7c e7cVar) {
        String str;
        switch (this.d) {
            case 0:
                if (e7cVar instanceof f7c) {
                    f7c f7cVar = (f7c) e7cVar;
                    HashSet hashSet = new HashSet();
                    int size = f7cVar.value.size();
                    for (int i = 0; i < size; i++) {
                        e7c e7cVar2 = f7cVar.value.get(i);
                        if (e7cVar2 instanceof i7c) {
                            double d = ((i7c) e7cVar2).value;
                            if (d == Math.rint(d) && Math.abs(d) < 9.223372036854776E18d) {
                                hashSet.add(Long.valueOf((long) d));
                            }
                        } else if (e7cVar2 instanceof k7c) {
                            String str2 = ((k7c) e7cVar2).value;
                            Long l = null;
                            if (str2 != null) {
                                try {
                                    l = Long.valueOf(Long.parseLong(str2));
                                } catch (NumberFormatException unused) {
                                }
                            }
                            if (l != null) {
                                hashSet.add(l);
                            }
                        }
                    }
                    if (!hashSet.equals((Set) this.g)) {
                        this.g = DesugarCollections.unmodifiableSet(hashSet);
                        HashSet hashSet2 = new HashSet();
                        Iterator it = hashSet.iterator();
                        while (it.hasNext()) {
                            hashSet2.add(Long.toString(((Long) it.next()).longValue()));
                        }
                        editor.putStringSet(e(), hashSet2);
                        break;
                    }
                }
                break;
            case 1:
                if (e7cVar instanceof f7c) {
                    f7c f7cVar2 = (f7c) e7cVar;
                    HashSet hashSet3 = new HashSet();
                    int size2 = f7cVar2.value.size();
                    for (int i2 = 0; i2 < size2; i2++) {
                        e7c e7cVar3 = f7cVar2.value.get(i2);
                        if ((e7cVar3 instanceof k7c) && (str = ((k7c) e7cVar3).value) != null) {
                            hashSet3.add(str);
                        }
                    }
                    if (!hashSet3.equals((Set) this.g)) {
                        this.g = DesugarCollections.unmodifiableSet(hashSet3);
                        editor.putStringSet(e(), new HashSet<>(hashSet3));
                        break;
                    }
                }
                break;
            default:
                if (e7cVar instanceof k7c) {
                    String str3 = ((k7c) e7cVar).value;
                    if (!TextUtils.equals(str3, (String) this.g)) {
                        this.g = str3;
                        editor.putString(e(), str3);
                        break;
                    }
                }
                break;
        }
        return true;
    }

    @Override // pr2
    public final boolean c(SharedPreferences.Editor editor) {
        switch (this.d) {
            case 0:
                if (this.f == 2 && !((Set) this.g).equals((Set) this.e)) {
                    this.g = (Set) this.e;
                    editor.remove(e());
                    break;
                }
                break;
            case 1:
                if (this.f == 2 && !((Set) this.g).equals((Set) this.e)) {
                    this.g = (Set) this.e;
                    editor.remove(e());
                    break;
                }
                break;
            default:
                if (this.f == 2 && !TextUtils.equals((String) this.g, (String) this.e)) {
                    this.g = (String) this.e;
                    editor.remove(e());
                    break;
                }
                break;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x007b A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0061 A[SYNTHETIC] */
    @Override // pr2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void d(SharedPreferences sharedPreferences) {
        Long valueOf;
        switch (this.d) {
            case 0:
                try {
                    Set<String> stringSet = sharedPreferences.getStringSet(e(), null);
                    if (stringSet == null) {
                        this.g = (Set) this.e;
                        break;
                    } else {
                        HashSet hashSet = new HashSet();
                        for (String str : stringSet) {
                            if (str != null) {
                                try {
                                    valueOf = Long.valueOf(Long.parseLong(str));
                                } catch (NumberFormatException unused) {
                                }
                                if (valueOf == null) {
                                    hashSet.add(valueOf);
                                }
                            }
                            valueOf = null;
                            if (valueOf == null) {
                            }
                        }
                        this.g = DesugarCollections.unmodifiableSet(hashSet);
                        break;
                    }
                } catch (ClassCastException e) {
                    xc4.g(e, true);
                    this.g = (Set) this.e;
                }
            case 1:
                try {
                    Set<String> stringSet2 = sharedPreferences.getStringSet(e(), null);
                    this.g = stringSet2 == null ? (Set) this.e : DesugarCollections.unmodifiableSet(new HashSet(stringSet2));
                    break;
                } catch (ClassCastException e2) {
                    xc4.g(e2, true);
                    this.g = (Set) this.e;
                    return;
                }
            default:
                try {
                    this.g = sharedPreferences.getString(e(), (String) this.e);
                    break;
                } catch (ClassCastException e3) {
                    xc4.g(e3, true);
                    this.g = (String) this.e;
                    return;
                }
        }
    }

    public final String toString() {
        switch (this.d) {
            case 0:
                return this.a + "=" + ((Set) this.g);
            case 1:
                return this.a + "=" + ((Set) this.g);
            default:
                return this.a + "=" + ((String) this.g);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zr2(int i, String str, String str2) {
        super(str);
        this.d = (byte) 2;
        this.e = str2;
        this.f = i;
        this.g = str2;
    }
}
