// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public abstract class vci {
    public static void a(jxc jxcVar) {
        jxcVar.can_upgrade = TLObject.hasFlag(jxcVar.flags, 8);
        if (jxcVar.sold_out_by_remains) {
            jxcVar.sold_out = jxcVar.limited && jxcVar.availability_remains <= 0;
        }
    }

    public static dsb b(cwc cwcVar) {
        dsb dsbVar = cwcVar.sticker;
        if (dsbVar != null) {
            return dsbVar;
        }
        ArrayList<ewc> arrayList = cwcVar.attributes;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            ewc ewcVar = arrayList.get(i);
            i++;
            ewc ewcVar2 = ewcVar;
            if (ewcVar2 instanceof swc) {
                return ((swc) ewcVar2).document;
            }
        }
        return null;
    }

    public static wk c(cwc cwcVar, xk xkVar) {
        ArrayList<ayc> arrayList = cwcVar.resell_amount;
        if (arrayList != null) {
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                ayc aycVar = arrayList.get(i);
                i++;
                ayc aycVar2 = aycVar;
                if ((aycVar2 instanceof cyc ? xk.b : xk.a) == xkVar) {
                    return wk.m(aycVar2);
                }
            }
        }
        return wk.j(0L, xkVar);
    }
}
