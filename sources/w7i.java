// default package

import android.graphics.Paint;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public abstract class w7i {
    public static void a(tfb tfbVar, LinkedHashMap linkedHashMap, ArrayList arrayList, SpannableStringBuilder spannableStringBuilder, dd0 dd0Var, Paint.FontMetricsInt fontMetricsInt) {
        dsb dsbVar = tfbVar.activate_animation;
        long j = dsbVar.id;
        pn e = e(dsbVar, Long.valueOf(j), fontMetricsInt);
        linkedHashMap.put(Long.valueOf(j), e);
        arrayList.add(Long.valueOf(j));
        SpannableString spannableString = new SpannableString(tfbVar.reaction);
        spannableString.setSpan(e, 0, spannableString.length(), 33);
        spannableStringBuilder.append((CharSequence) spannableString);
        if (dd0Var != null) {
            dd0Var.w(Long.valueOf(j), false);
        }
    }

    public static void b(zpc zpcVar, zpc zpcVar2, c1d c1dVar) {
        if (c1dVar != null) {
            int i = 0;
            boolean z = false;
            while (i < c1dVar.reactions.size()) {
                aqc aqcVar = c1dVar.reactions.get(i);
                if (zpcVar != null && d(aqcVar.reaction, zpcVar)) {
                    int i2 = aqcVar.count - 1;
                    aqcVar.count = i2;
                    if (i2 <= 0) {
                        c1dVar.reactions.remove(i);
                        i--;
                        i++;
                    }
                }
                if (zpcVar2 != null && d(aqcVar.reaction, zpcVar2)) {
                    aqcVar.count++;
                    z = true;
                }
                i++;
            }
            if (z) {
                return;
            }
            bqc bqcVar = new bqc();
            bqcVar.count = 1;
            bqcVar.reaction = zpcVar2;
            c1dVar.reactions.add(bqcVar);
        }
    }

    public static boolean c(zpc zpcVar, a69 a69Var) {
        if ((zpcVar instanceof eqc) && a69Var.g == 0 && TextUtils.equals(((eqc) zpcVar).emoticon, a69Var.f)) {
            return true;
        }
        if (!(zpcVar instanceof dqc)) {
            return false;
        }
        long j = a69Var.g;
        return j != 0 && ((dqc) zpcVar).document_id == j;
    }

    public static boolean d(zpc zpcVar, zpc zpcVar2) {
        if ((zpcVar instanceof eqc) && (zpcVar2 instanceof eqc) && TextUtils.equals(((eqc) zpcVar).emoticon, ((eqc) zpcVar2).emoticon)) {
            return true;
        }
        return (zpcVar instanceof dqc) && (zpcVar2 instanceof dqc) && ((dqc) zpcVar).document_id == ((dqc) zpcVar2).document_id;
    }

    public static pn e(dsb dsbVar, Long l, Paint.FontMetricsInt fontMetricsInt) {
        pn pnVar;
        if (dsbVar != null) {
            pnVar = new pn(dsbVar.id, 1.0f, fontMetricsInt);
            pnVar.document = dsbVar;
        } else {
            pnVar = new pn(l.longValue(), 1.0f, fontMetricsInt);
        }
        pnVar.cacheType = en.f();
        return pnVar;
    }

    public static void f(long j, int i, usd usdVar) {
        e R = LaunchActivity.R();
        if (R == null || usdVar == null) {
            return;
        }
        u56 u56Var = new u56(21, yhf.w0, R.getResourceProvider(), R.getContext(), R);
        u56Var.L2 = i;
        u56Var.m1(usdVar, true);
        u56Var.o1(j);
        u56Var.K2 = new c69(R, j);
        u56Var.show();
    }
}
