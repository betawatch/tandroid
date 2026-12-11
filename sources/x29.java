// default package

import android.content.Context;
import android.content.SharedPreferences;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class x29 extends xe9 {
    public final Context c;
    public final /* synthetic */ z29 d;

    public x29(z29 z29Var, Context context) {
        this.d = z29Var;
        this.c = context;
    }

    @Override // xe9
    public final boolean D(zf9 zf9Var) {
        int b = zf9Var.b();
        z29 z29Var = this.d;
        if (b == z29Var.G) {
            return z29Var.r;
        }
        if (zf9Var.b() == z29Var.Y) {
            return true;
        }
        switch (zf9Var.f) {
        }
        return z29Var.r;
    }

    @Override // df9
    public final int b() {
        return this.d.a0;
    }

    @Override // df9
    public final int d(int i) {
        z29 z29Var = this.d;
        if (i == z29Var.x || i == z29Var.M || i == z29Var.V || i == z29Var.R) {
            return 0;
        }
        if (i == z29Var.H || i == z29Var.I || i == z29Var.K || i == z29Var.J || i == z29Var.S || i == z29Var.T || i == z29Var.Y) {
            return 1;
        }
        if (i == z29Var.P || i == z29Var.X || i == z29Var.L || i == z29Var.U) {
            return 2;
        }
        if (i == z29Var.W) {
            return 3;
        }
        if (i == z29Var.N || i == z29Var.O) {
            return 4;
        }
        if (i == z29Var.y) {
            return 5;
        }
        if (i == z29Var.E || i == z29Var.Z) {
            return 6;
        }
        return (i == z29Var.F || i == z29Var.G || i == z29Var.Q) ? 7 : 0;
    }

    @Override // df9
    public final void t(zf9 zf9Var, int i) {
        int i2;
        int i3;
        int i4;
        int i5;
        TLObject M0;
        int i6;
        int i7;
        z29 z29Var = this.d;
        ewb ewbVar = z29Var.e;
        long j = z29Var.h;
        long j2 = z29Var.f;
        int i8 = zf9Var.f;
        View view = zf9Var.a;
        switch (i8) {
            case 0:
                yk5 yk5Var = (yk5) view;
                if (i != z29Var.x) {
                    if (i != z29Var.M) {
                        if (i != z29Var.V) {
                            if (i == z29Var.R) {
                                yk5Var.setText(jh6.M0(2131742850, null));
                                break;
                            }
                        } else {
                            yk5Var.setText(jh6.M0(2131747562, null));
                            break;
                        }
                    } else {
                        yk5Var.setText(jh6.M0(2131746297, null));
                        break;
                    }
                } else {
                    yk5Var.setText(jh6.M0(2131750429, null));
                    break;
                }
                break;
            case 1:
                avb avbVar = (avb) view;
                String p = pw7.p(j2, j, false);
                i2 = ((e) z29Var).currentAccount;
                SharedPreferences sharedPreferences = li7.s1(i2).Z3;
                if (i != z29Var.Y) {
                    hxb.X(avbVar.getTextView(), jwb.G6, ewbVar);
                    if (i != z29Var.H) {
                        if (i != z29Var.S) {
                            if (i != z29Var.I) {
                                if (i != z29Var.K) {
                                    if (i != z29Var.J) {
                                        if (i == z29Var.T) {
                                            int g = xz6.g("calls_vibrate_", p, sharedPreferences, 0);
                                            if (g != 0 && g != 4) {
                                                if (g != 1) {
                                                    if (g != 2) {
                                                        if (g == 3) {
                                                            avbVar.c(jh6.M0(2131743188, null), jh6.M0(2131748450, null), false, true);
                                                            break;
                                                        }
                                                    } else {
                                                        avbVar.c(jh6.M0(2131743188, null), jh6.M0(2131743186, null), false, true);
                                                        break;
                                                    }
                                                } else {
                                                    avbVar.c(jh6.M0(2131743188, null), jh6.M0(2131745016, null), false, true);
                                                    break;
                                                }
                                            } else {
                                                avbVar.c(jh6.M0(2131743188, null), jh6.M0(2131743187, null), false, true);
                                                break;
                                            }
                                        }
                                    } else {
                                        int g2 = xz6.g("smart_max_count_", p, sharedPreferences, 2);
                                        int g3 = xz6.g("smart_delay_", p, sharedPreferences, ru7.J2);
                                        if (g2 != 0) {
                                            avbVar.c(jh6.M0(2131744950, null), jh6.a0("SmartNotificationsInfo", null, 2131744948, Integer.valueOf(g2), jh6.G(g3 / 60, "Minutes", new Object[0])), false, z29Var.K != -1);
                                            break;
                                        } else {
                                            avbVar.c(jh6.M0(2131744950, null), jh6.M0(2131744949, null), false, z29Var.K != -1);
                                            break;
                                        }
                                    }
                                } else {
                                    int g4 = xz6.g("priority_", p, sharedPreferences, 3);
                                    if (g4 != 0) {
                                        if (g4 != 1 && g4 != 2) {
                                            if (g4 != 3) {
                                                if (g4 != 4) {
                                                    if (g4 == 5) {
                                                        avbVar.c(jh6.M0(2131747564, null), jh6.M0(2131747539, null), false, false);
                                                        break;
                                                    }
                                                } else {
                                                    avbVar.c(jh6.M0(2131747564, null), jh6.M0(2131747540, null), false, false);
                                                    break;
                                                }
                                            } else {
                                                avbVar.c(jh6.M0(2131747564, null), jh6.M0(2131747538, null), false, false);
                                                break;
                                            }
                                        } else {
                                            avbVar.c(jh6.M0(2131747564, null), jh6.M0(2131747537, null), false, false);
                                            break;
                                        }
                                    } else {
                                        avbVar.c(jh6.M0(2131747564, null), jh6.M0(2131747541, null), false, false);
                                        break;
                                    }
                                }
                            } else {
                                int g5 = xz6.g("vibrate_", p, sharedPreferences, 0);
                                if (g5 != 0 && g5 != 4) {
                                    if (g5 != 1) {
                                        if (g5 != 2) {
                                            if (g5 == 3) {
                                                String M02 = jh6.M0(2131743188, null);
                                                String M03 = jh6.M0(2131748450, null);
                                                if (z29Var.J == -1 && z29Var.K == -1) {
                                                    r11 = false;
                                                }
                                                avbVar.c(M02, M03, false, r11);
                                                break;
                                            }
                                        } else {
                                            String M04 = jh6.M0(2131743188, null);
                                            String M05 = jh6.M0(2131743186, null);
                                            if (z29Var.J == -1 && z29Var.K == -1) {
                                                r11 = false;
                                            }
                                            avbVar.c(M04, M05, false, r11);
                                            break;
                                        }
                                    } else {
                                        String M06 = jh6.M0(2131743188, null);
                                        String M07 = jh6.M0(2131745016, null);
                                        if (z29Var.J == -1 && z29Var.K == -1) {
                                            r11 = false;
                                        }
                                        avbVar.c(M06, M07, false, r11);
                                        break;
                                    }
                                } else {
                                    String M08 = jh6.M0(2131743188, null);
                                    String M09 = jh6.M0(2131743187, null);
                                    if (z29Var.J == -1 && z29Var.K == -1) {
                                        r11 = false;
                                    }
                                    avbVar.c(M08, M09, false, r11);
                                    break;
                                }
                            }
                        } else {
                            String string = sharedPreferences.getString(j10.i("ringtone_", p), jh6.M0(2131751558, null));
                            if (string.equals("NoSound")) {
                                string = jh6.M0(2131747813, null);
                            }
                            avbVar.c(jh6.M0(2131742812, null), string, false, false);
                            break;
                        }
                    } else {
                        String string2 = sharedPreferences.getString(j10.i("sound_", p), jh6.M0(2131744930, null));
                        long j3 = sharedPreferences.getLong("sound_document_id_" + p, 0L);
                        if (j3 != 0) {
                            TLRPC.Document c = z29Var.getMediaDataController().A0.c(j3);
                            string2 = c == null ? jh6.M0(2131751638, null) : hx7.h0(c, c.file_name_fixed);
                        } else if (string2.equals("NoSound")) {
                            string2 = jh6.M0(2131747813, null);
                        } else if (string2.equals("Default")) {
                            string2 = jh6.M0(2131744930, null);
                        }
                        avbVar.c(jh6.M0(2131744933, null), string2, false, true);
                        break;
                    }
                } else {
                    avbVar.b(jh6.M0(2131745759, null), false);
                    hxb.X(avbVar.getTextView(), jwb.q7, ewbVar);
                    break;
                }
                break;
            case 2:
                rtb rtbVar = (rtb) view;
                rtbVar.setFixedSize(0);
                if (i != z29Var.P) {
                    if (i != z29Var.X) {
                        if (i != z29Var.L) {
                            if (i == z29Var.U) {
                                rtbVar.setText(jh6.M0(2131742815, null));
                                break;
                            }
                        } else if (z29Var.K != -1) {
                            rtbVar.setText(jh6.M0(2131746529, null));
                            break;
                        } else {
                            rtbVar.setText("");
                            break;
                        }
                    } else {
                        rtbVar.setText(jh6.M0(2131747560, null));
                        break;
                    }
                } else {
                    rtbVar.setText(jh6.M0(2131746296, null));
                    break;
                }
                break;
            case 3:
                htb htbVar = (htb) view;
                String p2 = pw7.p(j2, j, false);
                i3 = ((e) z29Var).currentAccount;
                SharedPreferences sharedPreferences2 = li7.s1(i3).Z3;
                StringBuilder sb = new StringBuilder("color_");
                sb.append(p2);
                int g6 = sharedPreferences2.contains(sb.toString()) ? xz6.g("color_", p2, sharedPreferences2, -16776961) : fi3.y(j2) ? sharedPreferences2.getInt("GroupLed", -16776961) : sharedPreferences2.getInt("MessagesLed", -16776961);
                int i9 = 0;
                while (true) {
                    if (i9 < 9) {
                        if (htb.f[i9] == g6) {
                            g6 = htb.e[i9];
                        } else {
                            i9++;
                        }
                    }
                }
                htbVar.b(g6, jh6.M0(2131747561, null), false);
                break;
            case 4:
                ga9 ga9Var = (ga9) view;
                i4 = ((e) z29Var).currentAccount;
                SharedPreferences sharedPreferences3 = li7.s1(i4).Z3;
                int g7 = xz6.g("popup_", pw7.p(j2, j, false), sharedPreferences3, 0);
                if (g7 == 0) {
                    g7 = sharedPreferences3.getInt(fi3.y(j2) ? "popupGroup" : "popupAll", 0) != 0 ? 1 : 2;
                }
                if (i != z29Var.N) {
                    if (i == z29Var.O) {
                        ga9Var.c(jh6.M0(2131746758, null), g7 == 2, false);
                        ga9Var.setTag(2);
                        break;
                    }
                } else {
                    ga9Var.c(jh6.M0(2131746757, null), g7 == 1, true);
                    ga9Var.setTag(1);
                    break;
                }
                break;
            case 5:
                zic zicVar = (zic) view;
                if (fi3.D(j2)) {
                    i6 = ((e) z29Var).currentAccount;
                    M0 = li7.s1(i6).X1(Long.valueOf(j2));
                } else {
                    i5 = ((e) z29Var).currentAccount;
                    M0 = li7.s1(i5).M0(Long.valueOf(-j2));
                }
                zicVar.a(null, M0);
                break;
            case 6:
                mka mkaVar = (mka) view;
                boolean z = i > 0;
                r11 = i < z29Var.a0 - 1;
                if (mkaVar.c != z || mkaVar.d != r11) {
                    mkaVar.c = z;
                    mkaVar.d = r11;
                    int i10 = mkaVar.b;
                    if (i10 != 0) {
                        mkaVar.setBackgroundColor(i10);
                        break;
                    } else {
                        mkaVar.setBackground(null);
                        break;
                    }
                }
                break;
            case 7:
                ftb ftbVar = (ftb) view;
                i7 = ((e) z29Var).currentAccount;
                SharedPreferences sharedPreferences4 = li7.s1(i7).Z3;
                if (i != z29Var.F) {
                    if (i != z29Var.G) {
                        if (i == z29Var.Q) {
                            String i11 = j10.i("stories_", pw7.p(j2, j, false));
                            if (z29Var.b0 || (sharedPreferences4.contains("EnableAllStories") && sharedPreferences4.getBoolean("EnableAllStories", true))) {
                                r12 = true;
                            }
                            ftbVar.f(jh6.M0(2131744320, null), sharedPreferences4.getBoolean(i11, r12), true);
                            break;
                        }
                    } else {
                        String p3 = pw7.p(j2, j, false);
                        ftbVar.f(jh6.M0(2131748264, null), sharedPreferences4.getBoolean("content_preview_" + p3, true), true);
                        break;
                    }
                } else {
                    ftbVar.f(jh6.M0(2131747582, null), z29Var.r, true);
                    break;
                }
                break;
        }
    }

    @Override // df9
    public final zf9 x(ViewGroup viewGroup, int i) {
        View yk5Var;
        ewb ewbVar = this.d.e;
        Context context = this.c;
        switch (i) {
            case 0:
                yk5Var = new yk5(context, ewbVar);
                hxb.h(jwb.d6, ewbVar, yk5Var);
                break;
            case 1:
                yk5Var = new avb(0, ewbVar, context);
                hxb.h(jwb.d6, ewbVar, yk5Var);
                break;
            case 2:
                yk5Var = new rtb(context, ewbVar);
                break;
            case 3:
                yk5Var = new htb(context, ewbVar);
                hxb.h(jwb.d6, ewbVar, yk5Var);
                break;
            case 4:
                yk5Var = new ga9(context, ewbVar);
                hxb.h(jwb.d6, ewbVar, yk5Var);
                break;
            case 5:
                yk5Var = new zic(context, ewbVar);
                hxb.h(jwb.d6, ewbVar, yk5Var);
                break;
            case 6:
                yk5Var = new mka(context, (gp9) null);
                break;
            default:
                yk5Var = new ftb(context, ewbVar);
                hxb.h(jwb.d6, ewbVar, yk5Var);
                break;
        }
        return xz6.h(yk5Var, yk5Var, -1, -2);
    }

    @Override // df9
    public final void y(zf9 zf9Var) {
        int i = zf9Var.f;
        View view = zf9Var.a;
        z29 z29Var = this.d;
        if (i == 0) {
            ((yk5) view).a(null, z29Var.r);
            return;
        }
        if (i == 1) {
            avb avbVar = (avb) view;
            if (zf9Var.b() == z29Var.Y) {
                avbVar.a(null, true);
                return;
            } else {
                avbVar.a(null, z29Var.r);
                return;
            }
        }
        if (i == 2) {
            ((rtb) view).c(null, z29Var.r);
            return;
        }
        if (i == 3) {
            ((htb) view).a(null, z29Var.r);
            return;
        }
        if (i == 4) {
            ((ga9) view).b(null, z29Var.r);
            return;
        }
        if (i != 7) {
            return;
        }
        ftb ftbVar = (ftb) view;
        if (zf9Var.b() == z29Var.G) {
            ftbVar.e(null, z29Var.r);
        } else if (zf9Var.b() == z29Var.Q) {
            ftbVar.e(null, z29Var.r);
        } else {
            ftbVar.e(null, true);
        }
    }
}
