// default package

import java.util.ArrayList;
import java.util.regex.Pattern;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class vo5 {
    public int a;
    public byte[] b;
    public byte[] c;
    public byte[] d;
    public long e;
    public TLRPC.TL_fileLocationToBeDeprecated f;
    public String g;
    public cy9 h;
    public dsb i;
    public long j;
    public qnc k;
    public TLRPC.Photo l;
    public byte m;
    public r2c n;
    public a5c o;
    public byte p;
    public int q;
    public long r;
    public long s;
    public long t;
    public String u;
    public k6g v;

    public static vo5 a(int i, jlb jlbVar) {
        cob cobVar;
        r2c x2cVar;
        if (jlbVar == null || (cobVar = jlbVar.photo) == null) {
            return null;
        }
        if (i == 2) {
            if (cobVar.stripped_thumb == null) {
                return null;
            }
            vo5 vo5Var = new vo5();
            znc zncVar = new znc();
            vo5Var.k = zncVar;
            zncVar.type = "s";
            zncVar.bytes = jlbVar.photo.stripped_thumb;
            return vo5Var;
        }
        TLRPC.FileLocation fileLocation = i == 0 ? cobVar.photo_big : cobVar.photo_small;
        if (fileLocation == null) {
            return null;
        }
        if (!lc2.T(jlbVar)) {
            x2cVar = new x2c();
            x2cVar.chat_id = jlbVar.id;
        } else {
            if (jlbVar.access_hash == 0) {
                return null;
            }
            x2cVar = new t2c();
            x2cVar.channel_id = jlbVar.id;
            x2cVar.access_hash = jlbVar.access_hash;
        }
        r2c r2cVar = x2cVar;
        int i2 = jlbVar.photo.dc_id;
        if (i2 == 0) {
            i2 = fileLocation.dc_id;
        }
        vo5 j = j(fileLocation, 0, null, null, r2cVar, i, i2, null, null);
        j.s = jlbVar.photo.photo_id;
        return j;
    }

    public static vo5 b(dsb dsbVar) {
        if (dsbVar == null) {
            return null;
        }
        vo5 vo5Var = new vo5();
        vo5Var.i = dsbVar;
        vo5Var.c = dsbVar.key;
        vo5Var.d = dsbVar.iv;
        vo5Var.r = dsbVar.size;
        return vo5Var;
    }

    public static vo5 c(qnc qncVar, dsb dsbVar) {
        if ((qncVar instanceof znc) || (qncVar instanceof tnc)) {
            vo5 vo5Var = new vo5();
            vo5Var.k = qncVar;
            return vo5Var;
        }
        if (qncVar == null || dsbVar == null) {
            return null;
        }
        return j(qncVar.location, qncVar.size, null, dsbVar, null, 1, dsbVar.dc_id, null, qncVar.type);
    }

    public static vo5 d(hbd hbdVar, dsb dsbVar) {
        if (hbdVar == null || dsbVar == null) {
            return null;
        }
        vo5 j = j(hbdVar.location, hbdVar.size, null, dsbVar, null, 1, dsbVar.dc_id, null, hbdVar.type);
        if ("f".equals(hbdVar.type)) {
            j.p = (byte) 1;
            return j;
        }
        j.p = (byte) 2;
        return j;
    }

    public static vo5 e(TLRPC.FileLocation fileLocation) {
        if (fileLocation == null) {
            return null;
        }
        vo5 vo5Var = new vo5();
        TLRPC.TL_fileLocationToBeDeprecated tL_fileLocationToBeDeprecated = new TLRPC.TL_fileLocationToBeDeprecated();
        vo5Var.f = tL_fileLocationToBeDeprecated;
        tL_fileLocationToBeDeprecated.local_id = fileLocation.local_id;
        tL_fileLocationToBeDeprecated.volume_id = fileLocation.volume_id;
        tL_fileLocationToBeDeprecated.secret = fileLocation.secret;
        tL_fileLocationToBeDeprecated.dc_id = fileLocation.dc_id;
        return vo5Var;
    }

    public static vo5 f(qnc qncVar, TLObject tLObject) {
        if (tLObject instanceof TLRPC.Photo) {
            return h(qncVar, (TLRPC.Photo) tLObject);
        }
        if (tLObject instanceof dsb) {
            return c(qncVar, (dsb) tLObject);
        }
        if (!(tLObject instanceof a9c)) {
            return null;
        }
        if (!(qncVar instanceof znc) && !(qncVar instanceof tnc)) {
            return null;
        }
        vo5 vo5Var = new vo5();
        vo5Var.k = qncVar;
        return vo5Var;
    }

    public static vo5 g(String str) {
        if (str == null) {
            return null;
        }
        vo5 vo5Var = new vo5();
        vo5Var.g = str;
        return vo5Var;
    }

    public static vo5 h(qnc qncVar, TLRPC.Photo photo) {
        if ((qncVar instanceof znc) || (qncVar instanceof tnc)) {
            vo5 vo5Var = new vo5();
            vo5Var.k = qncVar;
            return vo5Var;
        }
        if (qncVar == null || photo == null) {
            return null;
        }
        int i = photo.dc_id;
        if (i == 0) {
            i = qncVar.location.dc_id;
        }
        return j(qncVar.location, qncVar.size, photo, null, null, 1, i, null, qncVar.type);
    }

    public static vo5 i(hbd hbdVar, TLRPC.Photo photo) {
        if (hbdVar == null || photo == null) {
            return null;
        }
        vo5 j = j(hbdVar.location, hbdVar.size, photo, null, null, 1, photo.dc_id, null, hbdVar.type);
        j.p = (byte) 2;
        if ((hbdVar.flags & 1) != 0) {
            j.j = (int) (hbdVar.video_start_ts * 1000.0d);
        }
        return j;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static vo5 j(TLRPC.FileLocation fileLocation, int i, TLRPC.Photo photo, dsb dsbVar, r2c r2cVar, int i2, int i3, a5c a5cVar, String str) {
        if (fileLocation == null) {
            return null;
        }
        if (photo == null && r2cVar == null && a5cVar == null && dsbVar == null) {
            return null;
        }
        vo5 vo5Var = new vo5();
        vo5Var.a = i3;
        vo5Var.l = photo;
        vo5Var.r = i;
        vo5Var.n = r2cVar;
        vo5Var.m = i2;
        vo5Var.o = a5cVar;
        if (!(fileLocation instanceof TLRPC.TL_fileLocationToBeDeprecated)) {
            TLRPC.TL_fileLocationToBeDeprecated tL_fileLocationToBeDeprecated = new TLRPC.TL_fileLocationToBeDeprecated();
            vo5Var.f = tL_fileLocationToBeDeprecated;
            tL_fileLocationToBeDeprecated.local_id = fileLocation.local_id;
            tL_fileLocationToBeDeprecated.volume_id = fileLocation.volume_id;
            tL_fileLocationToBeDeprecated.secret = fileLocation.secret;
            vo5Var.a = fileLocation.dc_id;
            vo5Var.b = fileLocation.file_reference;
            vo5Var.c = fileLocation.key;
            vo5Var.d = fileLocation.iv;
            vo5Var.e = fileLocation.secret;
            return vo5Var;
        }
        vo5Var.f = (TLRPC.TL_fileLocationToBeDeprecated) fileLocation;
        if (photo != null) {
            vo5Var.b = photo.file_reference;
            vo5Var.e = photo.access_hash;
            vo5Var.s = photo.id;
            vo5Var.u = str;
            return vo5Var;
        }
        if (dsbVar != null) {
            vo5Var.b = dsbVar.file_reference;
            vo5Var.e = dsbVar.access_hash;
            vo5Var.t = dsbVar.id;
            vo5Var.u = str;
        }
        return vo5Var;
    }

    public static vo5 k(qnc qncVar, dsb dsbVar, int i) {
        a5c a5cVar;
        if ((qncVar instanceof znc) || (qncVar instanceof tnc)) {
            vo5 vo5Var = new vo5();
            vo5Var.k = qncVar;
            return vo5Var;
        }
        if (qncVar != null && dsbVar != null) {
            Pattern pattern = ut6.X1;
            int i2 = 0;
            while (true) {
                if (i2 >= dsbVar.attributes.size()) {
                    break;
                }
                esb esbVar = dsbVar.attributes.get(i2);
                if (esbVar instanceof msb) {
                    a5c a5cVar2 = esbVar.stickerset;
                    if (!(a5cVar2 instanceof j5c)) {
                        a5cVar = a5cVar2;
                    }
                } else {
                    i2++;
                }
            }
            a5cVar = null;
            if (a5cVar != null) {
                vo5 j = j(qncVar.location, qncVar.size, null, null, null, 1, dsbVar.dc_id, a5cVar, qncVar.type);
                if (qncVar.type.equalsIgnoreCase("a")) {
                    j.p = (byte) 1;
                } else if (qncVar.type.equalsIgnoreCase("v")) {
                    j.p = (byte) 2;
                }
                j.q = i;
                return j;
            }
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:52:0x010a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static vo5 l(int i, int i2, w8d w8dVar) {
        u9d u9dVar;
        TLRPC.Photo photo;
        ArrayList<hbd> arrayList;
        ArrayList<hbd> arrayList2;
        ArrayList<hbd> arrayList3;
        TLRPC.Photo photo2;
        ArrayList<hbd> arrayList4;
        r2c b3cVar;
        if (w8dVar != null && (u9dVar = w8dVar.photo) != null) {
            if (i2 == 4 || i2 == 3) {
                rd7.w1(i);
                if (rd7.J2(w8dVar) && w8dVar.photo.has_video) {
                    x8d c2 = rd7.w1(i).c2(w8dVar.id);
                    if (c2 != null) {
                        if (!w8dVar.photo.personal || (photo2 = c2.personal_photo) == null || (arrayList4 = photo2.video_sizes) == null || arrayList4.isEmpty()) {
                            TLRPC.Photo photo3 = c2.profile_photo;
                            if (photo3 == null || photo3.id != w8dVar.photo.photo_id || (arrayList3 = photo3.video_sizes) == null || arrayList3.isEmpty()) {
                                TLRPC.Photo photo4 = c2.fallback_photo;
                                if (photo4 == null || photo4.id != w8dVar.photo.photo_id || (arrayList2 = photo4.video_sizes) == null || arrayList2.isEmpty()) {
                                    TLRPC.Photo photo5 = c2.profile_photo;
                                    if (photo5 != null && (arrayList = photo5.video_sizes) != null && !arrayList.isEmpty()) {
                                        photo = c2.profile_photo;
                                    }
                                } else {
                                    photo = c2.fallback_photo;
                                }
                            } else {
                                photo = c2.profile_photo;
                            }
                        } else {
                            photo = c2.personal_photo;
                        }
                        if (photo != null) {
                            ArrayList<hbd> arrayList5 = photo.video_sizes;
                            if (i2 == 4) {
                                return i(sc4.z(1000, arrayList5), photo);
                            }
                            hbd z = sc4.z(100, arrayList5);
                            int i3 = 0;
                            while (true) {
                                if (i3 >= photo.video_sizes.size()) {
                                    break;
                                }
                                if ("p".equals(photo.video_sizes.get(i3).type)) {
                                    z = photo.video_sizes.get(i3);
                                    break;
                                }
                                i3++;
                            }
                            return i(z, photo);
                        }
                    }
                    photo = null;
                    if (photo != null) {
                    }
                }
            } else if (i2 != 2) {
                TLRPC.FileLocation fileLocation = i2 == 0 ? u9dVar.photo_big : u9dVar.photo_small;
                if (fileLocation != null) {
                    if (w8dVar.access_hash != 0) {
                        b3cVar = new b3c();
                        b3cVar.user_id = w8dVar.id;
                        b3cVar.access_hash = w8dVar.access_hash;
                    } else if (w8dVar.fromMessageDialogId != 0 && w8dVar.fromMessageId != 0) {
                        b3cVar = new c3c();
                        b3cVar.user_id = w8dVar.id;
                        b3cVar.peer = rd7.w1(i).n1(w8dVar.fromMessageDialogId);
                        b3cVar.msg_id = w8dVar.fromMessageId;
                    }
                    r2c r2cVar = b3cVar;
                    int i4 = w8dVar.photo.dc_id;
                    if (i4 == 0) {
                        i4 = fileLocation.dc_id;
                    }
                    vo5 j = j(fileLocation, 0, null, null, r2cVar, i2, i4, null, null);
                    j.s = w8dVar.photo.photo_id;
                    return j;
                }
            } else if (u9dVar.stripped_thumb != null) {
                vo5 vo5Var = new vo5();
                znc zncVar = new znc();
                vo5Var.k = zncVar;
                zncVar.type = "s";
                zncVar.bytes = w8dVar.photo.stripped_thumb;
                return vo5Var;
            }
        }
        return null;
    }

    public static vo5 m(int i, int i2, TLObject tLObject) {
        if (tLObject instanceof w8d) {
            return l(i, i2, (w8d) tLObject);
        }
        if (tLObject instanceof jlb) {
            return a(i2, (jlb) tLObject);
        }
        return null;
    }

    public static vo5 n(w8d w8dVar) {
        return m(yhf.w0, 2, w8dVar);
    }

    public static vo5 o(String str) {
        if (str == null) {
            return null;
        }
        vo5 vo5Var = new vo5();
        vo5Var.g = str;
        vo5Var.p = (byte) 2;
        return vo5Var;
    }

    public static vo5 p(k6g k6gVar) {
        if (k6gVar == null) {
            return null;
        }
        vo5 vo5Var = new vo5();
        if (k6gVar.f) {
            vo5Var.g = k6gVar.a;
            return vo5Var;
        }
        vo5Var.v = k6gVar;
        vo5Var.r = k6gVar.d;
        return vo5Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0019, code lost:
    
        if (r0.rich_message == null) goto L39;
     */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0120  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0134  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0122  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String s(Object obj, Object obj2, Object obj3) {
        Object obj4;
        String str;
        vo5 vo5Var;
        a9c a9cVar;
        if (!(obj instanceof xcd)) {
            if (obj instanceof n57) {
                n57 n57Var = (n57) obj;
                if (n57Var.D != 29) {
                    a9c a9cVar2 = n57Var.k;
                    if (a9cVar2 != null) {
                    }
                }
            }
            str = "stripped" + ud4.o(obj);
            if (i21.a && (obj instanceof n57) && (a9cVar = ((n57) obj).k) != null && a9cVar.rich_message != null) {
                StringBuilder p = qm8.p("[richmedia] strippedKey=", str, " fullObject=");
                p.append(obj2 != null ? "null" : obj2.getClass().getSimpleName());
                p.append(" stripped=");
                s98.q(obj3 != null ? obj3.getClass().getSimpleName() : "null", p);
            }
            return str;
        }
        if (!(obj2 instanceof vo5) || ((obj4 = (vo5Var = (vo5) obj2).i) == null && (obj4 = vo5Var.k) == null && (obj4 = vo5Var.l) == null)) {
            obj4 = obj2;
        }
        if (obj4 == null) {
            str = "stripped" + ud4.o(obj) + "_" + obj3;
        } else if (obj4 instanceof dsb) {
            str = "stripped" + ud4.o(obj) + "_" + ((dsb) obj4).id;
        } else if (obj4 instanceof TLRPC.Photo) {
            str = "stripped" + ud4.o(obj) + "_" + ((TLRPC.Photo) obj4).id;
        } else if (obj4 instanceof qnc) {
            qnc qncVar = (qnc) obj4;
            if (qncVar.location != null) {
                str = "stripped" + ud4.o(obj) + "_" + qncVar.location.local_id + "_" + qncVar.location.volume_id;
            } else {
                str = "stripped" + ud4.o(obj);
            }
        } else {
            if (obj4 instanceof TLRPC.FileLocation) {
                TLRPC.FileLocation fileLocation = (TLRPC.FileLocation) obj4;
                str = "stripped" + ud4.o(obj) + "_" + fileLocation.local_id + "_" + fileLocation.volume_id;
            }
            str = "stripped" + ud4.o(obj);
        }
        if (i21.a) {
            StringBuilder p2 = qm8.p("[richmedia] strippedKey=", str, " fullObject=");
            p2.append(obj2 != null ? "null" : obj2.getClass().getSimpleName());
            p2.append(" stripped=");
            s98.q(obj3 != null ? obj3.getClass().getSimpleName() : "null", p2);
        }
        return str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final String q(Object obj, Object obj2, boolean z) {
        if (this.h != null) {
            return this.h.b.dc_id + "_" + this.h.b.id;
        }
        qnc qncVar = this.k;
        if ((qncVar instanceof znc) || (qncVar instanceof tnc)) {
            if (qncVar.bytes.length <= 0) {
                return null;
            }
            if (obj2 != 0) {
                this = obj2;
            }
            return s(obj, this, qncVar);
        }
        if (this.f != null) {
            return this.f.volume_id + "_" + this.f.local_id;
        }
        k6g k6gVar = this.v;
        if (k6gVar != null) {
            return Utilities.a(k6gVar.a);
        }
        dsb dsbVar = this.i;
        if (dsbVar == null) {
            String str = this.g;
            if (str != null) {
                return Utilities.a(str);
            }
            return null;
        }
        if (z || !(dsbVar instanceof bq3)) {
            if (dsbVar.id == 0 || dsbVar.dc_id == 0) {
                return null;
            }
            return this.i.dc_id + "_" + this.i.id;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(this.i.dc_id);
        sb.append("_");
        sb.append(this.i.id);
        sb.append("_");
        j1d j1dVar = ((bq3) dsbVar).a;
        sb.append(eve.p0(j1dVar));
        sb.append("_");
        sb.append(j1dVar.accent_color);
        sb.append("_");
        sb.append(j1dVar.message_colors.size() > 1 ? j1dVar.message_colors.get(1).intValue() : 0);
        sb.append("_");
        sb.append(j1dVar.message_colors.size() > 0 ? j1dVar.message_colors.get(0).intValue() : 0);
        return sb.toString();
    }

    public final long r() {
        int i;
        qnc qncVar = this.k;
        if (qncVar == null) {
            cy9 cy9Var = this.h;
            if (cy9Var != null) {
                ktc ktcVar = cy9Var.b;
                if (ktcVar != null) {
                    return ktcVar.size;
                }
            } else {
                dsb dsbVar = this.i;
                if (dsbVar != null) {
                    return dsbVar.size;
                }
                k6g k6gVar = this.v;
                if (k6gVar != null) {
                    i = k6gVar.d;
                }
            }
            return this.r;
        }
        i = qncVar.size;
        return i;
    }
}
