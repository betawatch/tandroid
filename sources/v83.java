// default package

import java.util.Calendar;
import java.util.Locale;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class v83 implements o06, ct7, te {
    public static final v83 b = new v83(0);
    public final /* synthetic */ byte a;

    public /* synthetic */ v83(byte b2) {
        this.a = b2;
    }

    @Override // ct7
    public final String c(int i) {
        switch (this.a) {
            case 17:
                return String.valueOf(i);
            case 18:
                switch (i) {
                    case 0:
                        return md6.M0(2131748728, null);
                    case 1:
                        return md6.M0(2131750752, null);
                    case 2:
                        return md6.M0(2131748289, null);
                    case 3:
                        return md6.M0(2131754126, null);
                    case 4:
                        return md6.M0(2131748268, null);
                    case 5:
                        return md6.M0(2131748706, null);
                    case 6:
                        return md6.M0(2131748708, null);
                    case 7:
                        return md6.M0(2131753849, null);
                    case 8:
                        return md6.M0(2131745088, null);
                    case 9:
                        return md6.M0(2131747362, null);
                    case 10:
                        return md6.M0(2131747367, null);
                    default:
                        return md6.M0(2131751528, null);
                }
            case 19:
                if (i == 0) {
                    return md6.M0(2131748137, null);
                }
                Calendar calendar = Calendar.getInstance();
                int i2 = calendar.get(1);
                calendar.add(6, i);
                long timeInMillis = calendar.getTimeInMillis();
                if (calendar.get(1) != i2) {
                    return md6.D0().x0().format(timeInMillis);
                }
                return md6.D0().z0().format(timeInMillis) + ", " + md6.D0().v0().format(timeInMillis);
            case 20:
            default:
                return md6.G(i + 1, "Times", new Object[0]);
            case 21:
                return String.format("%02d", Integer.valueOf(i));
            case 22:
                return String.format("%02d", Integer.valueOf(i));
            case 23:
                Calendar calendar2 = Calendar.getInstance();
                calendar2.set(5, 1);
                calendar2.set(2, i);
                return calendar2.getDisplayName(2, 1, Locale.getDefault());
            case 24:
                return String.format("%02d", Integer.valueOf(i));
            case 25:
                return String.format("%02d", Integer.valueOf(i));
            case 26:
                if (i == 0) {
                    return md6.M0(2131748137, null);
                }
                Calendar calendar3 = Calendar.getInstance();
                int i3 = calendar3.get(1);
                calendar3.add(6, i);
                long timeInMillis2 = calendar3.getTimeInMillis();
                return calendar3.get(1) == i3 ? md6.D0().v0().format(timeInMillis2) : md6.D0().x0().format(timeInMillis2);
            case 27:
                return String.format("%02d", Integer.valueOf(i));
            case 28:
                return String.format("%02d", Integer.valueOf(i));
        }
    }

    @Override // o06
    public final void k(Exception exc) {
        switch (this.a) {
            case 1:
                xc4.g(exc, true);
                break;
            default:
                xc4.g(exc, true);
                break;
        }
    }

    @Override // te
    public final void r(bf bfVar, int i) {
        bfVar.dismiss();
    }
}
